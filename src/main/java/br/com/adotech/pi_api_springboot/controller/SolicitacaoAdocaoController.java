package br.com.adotech.pi_api_springboot.controller;

import br.com.adotech.pi_api_springboot.database.model.SolicitacaoAdocaoEntity;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoAdocaoDto;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoResgateDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import br.com.adotech.pi_api_springboot.service.SolicitacaoAdocaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/solicitacoes-adocao")
@RequiredArgsConstructor

public class SolicitacaoAdocaoController {
    private final SolicitacaoAdocaoService solicitacaoAdocaoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<SolicitacaoAdocaoEntity> findAll() {
        return solicitacaoAdocaoService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public SolicitacaoAdocaoEntity findById(@PathVariable Integer id) throws NotFoundException{
        return solicitacaoAdocaoService.findById(id);
    }

    @PostMapping
    public ResponseEntity<SolicitacaoAdocaoDto> criarsolicitacao(@RequestBody SolicitacaoAdocaoDto dto) {
         SolicitacaoAdocaoDto criada = solicitacaoAdocaoService.criarSolicitacao(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }


    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<SolicitacaoAdocaoDto> atualizarSolicitacao(
            @PathVariable Integer id,
            @RequestParam String status){
        SolicitacaoAdocaoDto atualizada = solicitacaoAdocaoService.atualizarStatusAdocao(id, status);
        return ResponseEntity.ok(atualizada);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSolicitacao(@PathVariable Integer id) throws NotFoundException {
        solicitacaoAdocaoService.removerSolicitacao(id);
    }
}
