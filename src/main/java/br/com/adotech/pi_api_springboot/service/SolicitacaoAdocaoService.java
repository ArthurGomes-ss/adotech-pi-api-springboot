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

    @Transactional(rollbackFor = Exception.class)
    public SolicitacaoAdocaoEntity createSolicitacao(SolicitacaoAdocaoDto dto) throws NotFoundException {
        UsuarioEntity usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado com o ID: " + dto.getUsuarioId()));

        PetEntity pet = petRepository.findById(dto.getPetId())
                .orElseThrow(() -> new NotFoundException("Pet não encontrado com o ID: " + dto.getPetId()));

        SolicitacaoAdocaoEntity solicitacaoAdocao = SolicitacaoAdocaoEntity.builder()
                .usuario(usuario)
                .pet(pet)
                .status(dto.getStatus() != null ? dto.getStatus() : "PENDENTE")
                .observacoes(dto.getObservacoes())
                .build();

        return solicitacaoAdocaoRepository.save(solicitacaoAdocao);
    }

    @Transactional(rollbackFor = Exception.class)
    public SolicitacaoAdocaoEntity atualizarSolicitacao(SolicitacaoAdocaoDto dto, Integer id) throws NotFoundException{
       SolicitacaoAdocaoEntity solicitacaoExistente = findById(id);

       if (dto.getUsuarioId() != null){
           UsuarioEntity usuario = usuarioRepository.findById(dto.getUsuarioId())
                   .orElseThrow(()-> new NotFoundException("Usuário não encontrado com o ID: " + dto.getUsuarioId()));
           solicitacaoExistente.setUsuario(usuario);
       }

        if (dto.getPetId() != null){
            PetEntity pet = petRepository.findById(dto.getPetId())
                    .orElseThrow(()-> new NotFoundException("Pet não encontrado com o ID: " + dto.getPetId()));
            solicitacaoExistente.setPet(pet);
        }

        if (dto.getStatus() != null){
            solicitacaoExistente.setStatus(dto.getStatus());
        }

        solicitacaoExistente.setObservacoes(dto.getObservacoes());

        return solicitacaoAdocaoRepository.save(solicitacaoExistente);
    }

    @Transactional(rollbackFor = Exception.class)
    public void removerSolicitacao(Integer id) throws NotFoundException {
        SolicitacaoAdocaoEntity solicitacaoExistente = findById(id);
        solicitacaoAdocaoRepository.delete(solicitacaoExistente);
    }
}


