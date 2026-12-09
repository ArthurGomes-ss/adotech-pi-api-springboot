package br.com.adotech.pi_api_springboot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegistroUsuarioDto (
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotBlank String senha,
        String cpf,
        String role
) {}
