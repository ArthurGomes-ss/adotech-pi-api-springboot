package br.com.adotech.pi_api_springboot.service;

import br.com.adotech.pi_api_springboot.database.model.RoleEntity;
import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.database.repository.RoleRepository;
import br.com.adotech.pi_api_springboot.database.repository.UsuarioRepository;
import br.com.adotech.pi_api_springboot.dto.LoginDto;
import br.com.adotech.pi_api_springboot.dto.RegistroUsuarioDto;
import br.com.adotech.pi_api_springboot.dto.TokenResponseDto;
import br.com.adotech.pi_api_springboot.security.TokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;
    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public TokenResponseDto login(LoginDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.senha())
        );

        String token = tokenProvider.gerarToken(authentication);
        return new TokenResponseDto(token, "Bearer", dto.email());
    }

    @Transactional
    public void registrar(RegistroUsuarioDto dto) {
        if (usuarioRepository.existsByEmail(dto.email())){
            throw new IllegalArgumentException("Email já cadastrado!");
        }

        String nomeRole = (dto.role() != null && !dto.role().isBlank())? dto.role() : "ROLE_SOLICITANTE";
        RoleEntity role = roleRepository.findByNome(nomeRole)
                .orElseGet(() -> roleRepository.save(RoleEntity.builder().nome(nomeRole).build()));

        UsuarioEntity usuario = UsuarioEntity.builder()
                .nome(dto.nome())
                .email(dto.email())
                .senha(passwordEncoder.encode(dto.senha())) // Criptografa a senha no banco
                .cpf(dto.cpf())
                .roles(Set.of(role))
                .build();

        usuarioRepository.save(usuario);
    }

}
