package br.com.adotech.pi_api_springboot.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class SolicitacaoResgateDto {

        private Integer solicitanteId;
        private String nivelUrgencia;
        private String pontoReferencia;
        private String descricao;
        private String fotoUrl;
        @Schema(accessMode = Schema.AccessMode.READ_ONLY)
        private String status;
}

