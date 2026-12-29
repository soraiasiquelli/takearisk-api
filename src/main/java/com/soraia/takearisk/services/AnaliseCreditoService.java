
package com.soraia.takearisk.services;

import com.soraia.takearisk.models.AnaliseCredito;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.models.EnumEmprego;
import com.soraia.takearisk.repository.AnaliseCreditoRepository;
import com.soraia.takearisk.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class AnaliseCreditoService {

    private final ClienteRepository clienteRepository;
    private final AnaliseCreditoRepository analiseCreditoRepository;

    // Pontuação por idade
    public int calcularPontosIdade(int idade) {

        if (idade < 18) {
            return 0;
        } else if (idade <= 25) {
            return 60;
        } else if (idade <= 50) {
            return 100;
        } else if (idade <= 65) {
            return 80;
        } else {
            return 60;
        }
    }

    // Pontuação por dívidas
    public int calcularPontosDividas(BigDecimal dividas) {

        if (dividas.compareTo(BigDecimal.ZERO) == 0) {
            return 300;
        } else if (dividas.compareTo(BigDecimal.valueOf(1000)) <= 0) {
            return 200;
        } else if (dividas.compareTo(BigDecimal.valueOf(5000)) <= 0) {
            return 100;
        } else {
            return 0;
        }
    }

    // Pontuação por renda
    public int calcularPontosRenda(BigDecimal renda) {

        if (renda.compareTo(BigDecimal.valueOf(1500)) <= 0) {
            return 100;
        } else if (renda.compareTo(BigDecimal.valueOf(3000)) <= 0) {
            return 200;
        } else if (renda.compareTo(BigDecimal.valueOf(6000)) <= 0) {
            return 300;
        } else {
            return 400;
        }
    }

    // Pontuação por emprego
    public int calcularPontosEmprego(EnumEmprego emprego) {

        return switch (emprego) {
            case PJ -> 140;
            case CLT -> 200;
            case ESTAG -> 80;
        };
    }

    // Cálculo do score total
    public int calcularScore(Cliente cliente) {

        int pontosIdade = calcularPontosIdade(cliente.getIdade());
        int pontosDividas = calcularPontosDividas(cliente.getDividas());
        int pontosRenda = calcularPontosRenda(cliente.getRenda());
        int pontosEmprego = calcularPontosEmprego(cliente.getEmprego());

        return pontosIdade
                + pontosDividas
                + pontosRenda
                + pontosEmprego;
    }

    // Realização da análise de crédito
    public AnaliseCredito realizarAnalise(Cliente cliente) {

        int score = calcularScore(cliente);

        String resultado;

        if (score <= 600) {
            resultado = "REPROVADO";
        } else {
            resultado = "APROVADO";
        }

        AnaliseCredito analise = new AnaliseCredito();

        analise.setScore(score);
        analise.setCliente(cliente);
        analise.setResultado(resultado);
        analise.setData_analise(LocalDateTime.now());

        return analiseCreditoRepository.save(analise);
    }
}
