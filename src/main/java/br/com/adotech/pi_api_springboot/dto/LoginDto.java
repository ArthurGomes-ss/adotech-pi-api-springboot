package br.com.adotech.pi_api_springboot.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDto(
    @NotBlank String email,
    @NotBlank String senha
) {}

