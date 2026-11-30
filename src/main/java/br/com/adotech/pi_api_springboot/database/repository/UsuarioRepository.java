package br.com.adotech.pi_api_springboot.database.repository;

import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {

}
