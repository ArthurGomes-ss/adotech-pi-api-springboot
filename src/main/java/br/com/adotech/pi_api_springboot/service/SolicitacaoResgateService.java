package br.com.adotech.pi_api_springboot.service;

import br.com.adotech.pi_api_springboot.database.model.PetEntity;
import br.com.adotech.pi_api_springboot.database.model.SolicitacaoAdocaoEntity;
import br.com.adotech.pi_api_springboot.database.model.SolicitacaoResgateEntity;
import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.database.repository.PetRepository;
import br.com.adotech.pi_api_springboot.database.repository.SolicitacaoResgateRepository;
import br.com.adotech.pi_api_springboot.database.repository.UsuarioRepository;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoAdocaoDto;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoResgateDto;
import br.com.adotech.pi_api_springboot.dto.UsuarioDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor

public class SolicitacaoResgateService {

    private final PetRepository petRepository;
    private final SolicitacaoResgateRepository solicitacaoResgateRepository;
    private final UsuarioRepository usuarioRepository;

    // Buscar todos as solicitações de resgate no MySQL
    @Transactional(readOnly = true)
    public List<SolicitacaoResgateEntity> findAll()
    {
        return solicitacaoResgateRepository.findAll();
    }

    // Buscar a solicitação de resgate por ID no MySql
    @Transactional(readOnly = true)
    public SolicitacaoResgateEntity findById(Integer id) throws NotFoundException {
        return solicitacaoResgateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Solicitação de resgate não encontrada com o ID: " + id));
    }

    // cadastro, com status inicial fixo em "PENDENTE"
   @Transactional
    public SolicitacaoResgateDto createSolicitacao (SolicitacaoResgateDto dto){
        SolicitacaoResgateEntity resgate = new SolicitacaoResgateEntity();

        UsuarioEntity solicitante = usuarioRepository.findById(dto.getSolicitanteId())
                .orElseThrow(()-> new RuntimeException("Solicitante não encontrado com o Id: " + dto.getSolicitanteId()));

        resgate.setSolicitante(solicitante);
        resgate.setNivelUrgencia(dto.getPontoReferencia());
        resgate.setPontoReferencia(dto.getPontoReferencia());
        resgate.setDescricao(dto.getDescricao());
        resgate.setFotoUrl((dto.getFotoUrl()));

        //Status travado no backend ao criar
        resgate.setStatus("PENDENTE");

        SolicitacaoResgateEntity salva = solicitacaoResgateRepository.save(resgate);

        return SolicitacaoResgateDto.builder()
                .solicitanteId(salva.getSolicitante() != null ? salva.getSolicitante().getId() : null)
                .nivelUrgencia(salva.getNivelUrgencia())
                .pontoReferencia(salva.getPontoReferencia())
                .descricao(salva.getDescricao())
                .fotoUrl(salva.getFotoUrl())
                .status(salva.getStatus())
                .build();
   }

   //Conclui o resgate e cria o Pet como "DISPONIVEL"
    @Transactional
    public SolicitacaoResgateDto concluirResgateECriarPet(Integer idResgate, String nomeAnimal, String especie, String porte, String idadeAproximada) {
        // Busca o resgate pelo Id
        SolicitacaoResgateEntity resgate = solicitacaoResgateRepository.findById(idResgate)
                .orElseThrow(() -> new RuntimeException("Solicitação de resgate não encontrada com o ID: " + idResgate));

        // Atualiza o status do resgate para CONCLUIDO
        resgate.setStatus("CONCLUIDO");

        // Regra de negócio: instancia e salva o novo Pet como DISPONIVEL
        PetEntity novoPet = PetEntity.builder()
                .nome(nomeAnimal != null ? nomeAnimal : "Pet Resgatado")
                .especie(especie)
                .porte(porte)
                .idadeAproximada(idadeAproximada)
                .descricao(resgate.getDescricao())
                .fotoUrl(resgate.getFotoUrl())
                .status("DISPONIVEL")
                .build();

        petRepository.save(novoPet);

        // Salva as alterações da solicitação no banco
        SolicitacaoResgateEntity resgateAtualizado = solicitacaoResgateRepository.save(resgate);

        // Monta o DTO diretamente usando os atributos da entidade
        return SolicitacaoResgateDto.builder()
                .solicitanteId(resgateAtualizado.getSolicitante() != null ? resgateAtualizado.getSolicitante().getId() : null)
                .nivelUrgencia(resgateAtualizado.getNivelUrgencia())
                .pontoReferencia(resgate.getPontoReferencia())
                .descricao(resgateAtualizado.getDescricao())
                .fotoUrl(resgateAtualizado.getFotoUrl())
                .status(resgateAtualizado.getStatus())
                .build();
    }

    // Deletar solicitação
    @Transactional(rollbackFor = Exception.class)
    public void removerSolicitacao(Integer id) throws NotFoundException {
       SolicitacaoResgateEntity solicitacao = findById(id);
        solicitacaoResgateRepository.delete(solicitacao);
    }
}

