package br.com.adotech.pi_api_springboot.service;

import br.com.adotech.pi_api_springboot.database.model.SolicitacaoResgateEntity;
import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.database.repository.SolicitacaoResgateRepository;
import br.com.adotech.pi_api_springboot.database.repository.UsuarioRepository;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoResgateDto;
import br.com.adotech.pi_api_springboot.dto.UsuarioDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor

public class SolicitacaoResgateService {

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

    // Salvar/criar/cadastrar uma solicitação de resgate no MySQL
    @Transactional(rollbackFor = Exception.class)
    public SolicitacaoResgateEntity createSolicitacao(SolicitacaoResgateDto dto) throws NotFoundException {
        UsuarioEntity solicitante = usuarioRepository.findById(dto.getSolicitanteId())
                .orElseThrow(()-> new NotFoundException("Solicitante não encontrado com o ID: " + dto.getSolicitanteId()));

        SolicitacaoResgateEntity solicitacao = SolicitacaoResgateEntity.builder()
                .solicitante(solicitante)
                .nivelUrgencia(dto.getNivelUrgencia())
                .pontoReferencia(dto.getPontoReferencia())
                .descricao(dto.getDescricao())
                .status(dto.getStatus() != null ? dto.getStatus() : "PENDENTE")
                .build();

        return solicitacaoResgateRepository.save(solicitacao);
    }

    // Deletar solicitação
    @Transactional(rollbackFor = Exception.class)
    public void removerSolicitacao(Integer id) throws NotFoundException {
       SolicitacaoResgateEntity solicitacao = findById(id);
        solicitacaoResgateRepository.delete(solicitacao);
    }
}

