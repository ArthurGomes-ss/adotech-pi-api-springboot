package br.com.adotech.pi_api_springboot.controller;

import br.com.adotech.pi_api_springboot.database.model.PetEntity;
import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.dto.PetDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import br.com.adotech.pi_api_springboot.service.PetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/pets")
@RequiredArgsConstructor

public class PetController {

        private final PetService petService;
        @GetMapping
        @ResponseStatus(HttpStatus.OK)
        public List<PetEntity> findAll() {
            return petService.findAll();
        }

        @GetMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public PetEntity findBYId(@PathVariable Integer id) throws NotFoundException {
                return petService.findById(id);
        }

        @GetMapping("/disponiveis")
        public ResponseEntity<List<PetDto>> listarDisponiveis(){
                return ResponseEntity.ok(petService.listarPetsDisponiveis());
        }

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public PetEntity createPet(@Valid @RequestBody PetDto dto) {
            return petService.createPet(dto);
        }

        @PutMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public PetEntity updateUsuario(@PathVariable Integer id, @Valid @RequestBody PetDto dto) throws NotFoundException {
            return petService.atualizarPet(dto, id);
        }

        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void removerPet(@PathVariable Integer id) throws NotFoundException {
            petService.removerPet(id);
        }
}
