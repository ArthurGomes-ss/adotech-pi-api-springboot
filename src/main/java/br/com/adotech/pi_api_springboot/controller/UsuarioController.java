package br.com.adotech.pi_api_springboot.controller;

import br.com.adotech.pi_api_springboot.database.model.UsuarioEntity;
import br.com.adotech.pi_api_springboot.dto.UsuarioDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import br.com.adotech.pi_api_springboot.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/usuarios")
@RequiredArgsConstructor

public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UsuarioEntity> findAll() {
        return usuarioService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
   public UsuarioEntity findBYId(@PathVariable Integer id) throws NotFoundException {
        return usuarioService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioEntity createUsuario(@Valid @RequestBody UsuarioDto dto) {
        return usuarioService.createUsuario(dto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioEntity updateUsuario(@PathVariable Integer id, @Valid @RequestBody UsuarioDto dto) throws NotFoundException {
        return usuarioService.atualizarUsuario(dto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUsuario(@PathVariable Integer id) throws NotFoundException {
        usuarioService.removerUsuario(id);
    }

}
