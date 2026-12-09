package br.com.adotech.pi_api_springboot.dto;

public record TokenResponseDto(
        String token,
        String tipo,
        String email
) {}
