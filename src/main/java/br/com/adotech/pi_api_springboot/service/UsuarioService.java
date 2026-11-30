package br.com.adotech.pi_api_springboot.service;

import br.com.adotech.pi_api_springboot.database.model.PetEntity;
import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.database.repository.UsuarioRepository;
import br.com.adotech.pi_api_springboot.dto.PetDto;
import br.com.adotech.pi_api_springboot.dto.UsuarioDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Buscar todos os usuários no MySQL
    @Transactional(readOnly = true)
    public List<UsuarioEntity> findAll()
    {
        return usuarioRepository.findAll();
    }

    // Buscar usuário por ID no MySql
    @Transactional(readOnly = true)
    public UsuarioEntity findById(Integer id) throws NotFoundException {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado com o ID: " + id));
    }

    // Salvar/criar/cadastrar um novo usuário no MySQL
    @Transactional(rollbackFor = Exception.class)
    public UsuarioEntity createUsuario(UsuarioDto dto) {
        UsuarioEntity novoUsuario = UsuarioEntity.builder()
                .nome(dto.getNome())
                .cpf(dto.getCpf())
                .endereco(dto.getEndereco())
                .tipo(dto.getTipo())
                .email(dto.getEmail())
                .senha(dto.getSenha())
                .build();

        return usuarioRepository.save(novoUsuario);
    }

    // Atualizar os dados de um usuário cadastrado no MySQL
    @Transactional(rollbackFor = Exception.class)
    public UsuarioEntity atualizarUsuario(UsuarioDto dto, Integer id) throws NotFoundException {
        UsuarioEntity usuarioExistente = findById(id);

        usuarioExistente.setNome(dto.getNome());
        usuarioExistente.setCpf(dto.getCpf());
        usuarioExistente.setEndereco(dto.getEndereco());
        if (dto.getTipo() != null){
            usuarioExistente.setTipo(dto.getTipo());
        }
        usuarioExistente.setEmail(dto.getEmail());
        usuarioExistente.setSenha(dto.getSenha());

        return usuarioRepository.save(usuarioExistente);
    }

    // Deletar um usuário do MySQL
    @Transactional(rollbackFor = Exception.class)
    public void removerUsuario(Integer id) throws NotFoundException {
        UsuarioEntity usuarioExistente = findById(id);
        usuarioRepository.delete(usuarioExistente);
    }
}