package com.soraia.takearisk.models;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="cliente")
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

    @Column(nullable = false)
    private Double dividas;

    @Column(nullable = false)
    private Double renda;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public EnumEmprego getEmprego() {
        return emprego;
    }

    public void setEmprego(EnumEmprego emprego) {
        this.emprego = emprego;
    }

    public Double getDividas() {
        return dividas;
    }

    public void setDividas(Double dividas) {
        this.dividas = dividas;
    }

    public Double getRenda() {
        return renda;
    }

    public void setRenda(Double renda) {
        this.renda = renda;
    }
}
