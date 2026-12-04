package br.com.adotech.pi_api_springboot.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class SolicitacaoAdocaoDto {

    @NotNull(message = "O ID do usuário é obrigatório")
    private Integer usuarioId;

    @NotNull(message = "O ID do pet é obrigatório")
    private Integer petId;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private String status;
    private String observacoes;
}
