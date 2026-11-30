package br.com.adotech.pi_api_springboot.database.repository;

import br.com.adotech.pi_api_springboot.database.model.SolicitacaoResgateEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface SolicitacaoResgateRepository extends JpaRepository<SolicitacaoResgateEntity, Integer> {

    @Query("SELECT s FROM SolicitacaoResgateEntity s JOIN FETCH s.solicitante")
    List<SolicitacaoResgateEntity> findAllComSolicitante();
}
