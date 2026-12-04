package br.com.adotech.pi_api_springboot.database.repository;

import br.com.adotech.pi_api_springboot.database.model.PetEntity;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


@Repository
public interface PetRepository extends JpaRepository<PetEntity, Integer>{

    List<PetEntity> findByStatus(String status);
}
