package br.com.adotech.pi_api_springboot.database.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_solicitacoes_adocao")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

public class SolicitacaoAdocaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // relacionamento com carregamento preguiçoso (LAZY)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    @ToString.Exclude
    private UsuarioEntity usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id", nullable = false)
    @ToString.Exclude
    private PetEntity pet;

    @Column(nullable = false, length = 30)
    private String status; // ex.: FORMULARIO_ENVIADO, EM_ANALISE, APROVADO, RECUSADO

    @Column(columnDefinition = "TEXT")
    private String observacoes;
}
