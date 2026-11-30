package br.com.adotech.pi_api_springboot.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_pets")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

public class PetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String especie; // ex.: cachorro, gato...

    @Column(length = 30)
    private String porte; // ex.: pequeno, médio, grande

    @Column(name = "idade_aproximada", length = 30)
    private String idadeAproximada;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "foto_url")
    private String fotoUrl;

    @Column(nullable = false, length = 30)
    private String status; // ex.: disponível, em_processo, adotado

}
