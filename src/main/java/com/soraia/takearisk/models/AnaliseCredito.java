package com.soraia.takearisk.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
@Entity
@Table(name="analise_credito")
@Data
public class AnaliseCredito {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn
    private Cliente cliente;

    @Column(nullable = false)
    private int score;

    @Column(nullable = false)
    private LocalDateTime data_analise;

    @Column(nullable = false)
    private String resultado;



}
