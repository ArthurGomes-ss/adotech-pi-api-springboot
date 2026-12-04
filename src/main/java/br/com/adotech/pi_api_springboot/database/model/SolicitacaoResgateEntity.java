package br.com.adotech.pi_api_springboot.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_solicitacoes_resgate")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

public class SolicitacaoResgateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitante_id", nullable = false)
    private UsuarioEntity solicitante;

    @Column(name = "nivel_urgencia", nullable = false, length = 30)
    private String nivelUrgencia; // ex.: ALTO, MEDIO, BAIXO

    @Column(name = "ponto_referencia", length = 30)
    private String pontoReferencia;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "foto_url", length = 100)
    private String fotoUrl;

    @Column(nullable = false, length = 30)
    private String status;
}
