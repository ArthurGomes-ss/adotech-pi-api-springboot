package br.com.adotech.pi_api_springboot.controller;
import br.com.adotech.pi_api_springboot.database.model.SolicitacaoResgateEntity;
import br.com.adotech.pi_api_springboot.dto.SolicitacaoResgateDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import br.com.adotech.pi_api_springboot.service.SolicitacaoResgateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/solicitacoes-resgate")
@RequiredArgsConstructor
public class SolicitacaoResgateController {


        private final SolicitacaoResgateService solicitacaoResgateService;

        @GetMapping
        @ResponseStatus(HttpStatus.OK)
        public List<SolicitacaoResgateEntity> findAll() {
            return solicitacaoResgateService.findAll();
        }

        @GetMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public SolicitacaoResgateEntity findById(@PathVariable Integer id) throws NotFoundException {
            return solicitacaoResgateService.findById(id);
        }

        @PostMapping
        public ResponseEntity<SolicitacaoResgateDto> createSolicitacao(@RequestBody SolicitacaoResgateDto dto){
            SolicitacaoResgateDto criada = solicitacaoResgateService.createSolicitacao(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(criada);
        }

        @PutMapping("/{id}")
        public ResponseEntity<SolicitacaoResgateDto> concluirResgate(
           @PathVariable Integer id,
           @RequestParam(required = false) String nomeAnimal,
           @RequestParam String especie,
           @RequestParam String porte,
           @RequestParam String idadeAproximada) {

            SolicitacaoResgateDto concluida = solicitacaoResgateService.concluirResgateECriarPet(
                    id, nomeAnimal, especie, porte, idadeAproximada);
            return ResponseEntity.ok(concluida);
        }

        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void deleteSolicitacao(@PathVariable Integer id) throws NotFoundException {
            solicitacaoResgateService.removerSolicitacao(id);
        }
    }


