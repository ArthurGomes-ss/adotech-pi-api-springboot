package br.com.adotech.pi_api_springboot.database.repository;

import br.com.adotech.pi_api_springboot.database.model.SolicitacaoAdocaoEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SolicitacaoAdocaoRepository extends JpaRepository<SolicitacaoAdocaoEntity, Integer> {

    // JPQL JOIN FETCH: Carrega o Usuário e o Pet juntos na mesma consulta
    @Query("SELECT s FROM SolicitacaoAdocaoEntity s JOIN FETCH s.usuario JOIN FETCH s.pet")
    List<SolicitacaoAdocaoEntity> findAllComRelacionamento();

    @Query("SELECT s FROM SolicitacaoAdocaoEntity s JOIN FETCH s.usuario JOIN FETCH s.pet WHERE s.id = :id")
    Optional<SolicitacaoAdocaoEntity> findByComRelacionamento(Integer id);
}
