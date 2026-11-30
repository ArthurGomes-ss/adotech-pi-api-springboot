package br.com.adotech.pi_api_springboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class PetDto {

    @NotBlank(message = "O nome do pet é obrigatório")
    private String nome;

    @NotBlank(message = "A espécie é obrigatória")
    private String especie;

    private String porte;
    private String idadeAproximada;
    private String descricao;
    private String fotoUrl;
    private String status;
}
