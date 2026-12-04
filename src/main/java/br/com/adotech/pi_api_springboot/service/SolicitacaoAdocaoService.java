package br.com.adotech.pi_api_springboot.service;
import br.com.adotech.pi_api_springboot.database.model.PetEntity;
import br.com.adotech.pi_api_springboot.database.model.SolicitacaoAdocaoEntity;
import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.database.repository.PetRepository;
import br.com.adotech.pi_api_springboot.database.repository.SolicitacaoAdocaoRepository;
import br.com.adotech.pi_api_springboot.database.repository.UsuarioRepository;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoAdocaoDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class SolicitacaoAdocaoService {

    // Transações acionadas via @Transactional

    private final SolicitacaoAdocaoRepository solicitacaoAdocaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PetRepository petRepository;

    @Transactional(readOnly = true)
    public List<SolicitacaoAdocaoEntity> findAll() {
        return solicitacaoAdocaoRepository.findAllComRelacionamento();
    }

    @Transactional(readOnly = true)
    public SolicitacaoAdocaoEntity findById(Integer id) throws NotFoundException {
        return solicitacaoAdocaoRepository.findByComRelacionamento(id)
                .orElseThrow(()-> new NotFoundException("Solicitação de adoção não encontrada com o ID: " + id));
    }

    @Transactional
    // Busca a solicitação pelo Id
    public SolicitacaoAdocaoDto atualizarStatusAdocao(Integer idSolicitacao, String novoStatus) {
        SolicitacaoAdocaoEntity solicitacao = solicitacaoAdocaoRepository.findById(idSolicitacao)
                .orElseThrow(() -> new RuntimeException("Solicitação não encontrada com o ID: " + idSolicitacao));

        // Atualiza o status da solicitação
        solicitacao.setStatus(novoStatus);

        // Regra de negócio: se for APROVADO, altera o status do pet para adotado
        if ("APROVADO".equalsIgnoreCase(novoStatus)){
            PetEntity pet = solicitacao.getPet();
            if (pet != null) {
                pet.setStatus("ADOTADO");
                petRepository.save(pet); // salva no BD (mySQL)
            }
        }

        SolicitacaoAdocaoEntity atualizada = solicitacaoAdocaoRepository.save(solicitacao);
        // Retorna montando o DTO direto no return
        return SolicitacaoAdocaoDto.builder()
                .petId(atualizada.getPet() != null ? atualizada.getPet().getId() : null)
                .usuarioId(atualizada.getUsuario() != null ? atualizada.getUsuario().getId() : null)
                .observacoes(atualizada.getObservacoes())
                .status(atualizada.getStatus())
                .build();
    }

    @Transactional
    public SolicitacaoAdocaoDto criarSolicitacao(SolicitacaoAdocaoDto dto)  {
        SolicitacaoAdocaoEntity solicitacao = new SolicitacaoAdocaoEntity();

        // Busca o pet e guarda numa variável
        PetEntity pet = petRepository.findById(dto.getPetId())
                .orElseThrow(()-> new RuntimeException("Pet não encontrado com o Id: " + dto.getPetId()));

        // "Trava" se o pet já foi adotado, interrompendo e enviando mensagem de erro
        if ("ADOTADO".equalsIgnoreCase(pet.getStatus())){
            throw new RuntimeException("Este pet já foi adotado e não aceita novas solicitações.");
        }

        // Busca o usuário
        UsuarioEntity usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(()-> new RuntimeException("Usuário não encontrado com o Id: " + dto.getUsuarioId()));

        // Associa as entidades e o status inicial
        solicitacao.setPet(pet);
        solicitacao.setUsuario(usuario);
        solicitacao.setObservacoes(dto.getObservacoes());
        solicitacao.setStatus("EM_ANALISE");

        // Salva no bd
        SolicitacaoAdocaoEntity salva = solicitacaoAdocaoRepository.save(solicitacao);

        // Retorna o DTO
        return SolicitacaoAdocaoDto.builder()
                .petId(salva.getPet().getId())
                .usuarioId(salva.getUsuario().getId())
                .observacoes(salva.getObservacoes())
                .status(salva.getStatus())
                .build();
    }

    @Transactional(rollbackFor = Exception.class)
    public void removerSolicitacao(Integer id) throws NotFoundException {
        SolicitacaoAdocaoEntity solicitacaoExistente = findById(id);
        solicitacaoAdocaoRepository.delete(solicitacaoExistente);
    }
}


