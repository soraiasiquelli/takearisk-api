
package com.soraia.takearisk.models;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int idade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnumEmprego emprego;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal dividas;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal renda;
}
