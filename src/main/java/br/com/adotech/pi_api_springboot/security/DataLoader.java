package br.com.adotech.pi_api_springboot.security;

import br.com.adotech.pi_api_springboot.database.model.RoleEntity;
import br.com.adotech.pi_api_springboot.database.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.findByNome("ROLE_SOLICITANTE").isEmpty()){
            roleRepository.save(RoleEntity.builder().nome("ROLE_SOLICITANTE").build());
        }
        if (roleRepository.findByNome("ROLE_ADMIN").isEmpty()){
            roleRepository.save(RoleEntity.builder().nome("ROLE_ADMIN").build());
        }
    }
}
