package br.com.adotech.pi_api_springboot.database.repository;

import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
    Optional <UsuarioEntity> findByEmail(String email);
    boolean existsByEmail(String email);
}
