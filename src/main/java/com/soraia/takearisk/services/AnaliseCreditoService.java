package com.soraia.takearisk.services;

import com.soraia.takearisk.models.AnaliseCredito;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.models.EnumEmprego;
import com.soraia.takearisk.repository.AnaliseCreditoRepository;
import com.soraia.takearisk.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
@Service
public class AnaliseCreditoService {
    private  final ClienteRepository clienteRepository;
    private final AnaliseCreditoRepository analiseCreditoRepository;

    public int calcularPontosIdade(int idade){

        int pontos = 0;

        if (idade < 18) {
            pontos = 0;
        } else if (idade >= 18 && idade <= 25) {
            pontos = 60;
        } else if (idade >= 26 && idade <= 50) {
            pontos = 100;
        } else if (idade >= 51 && idade <= 65) {
            pontos = 80;
        } else {
            pontos = 60;
        }

        return pontos;

    }

    public int calcularPontosDividas(Double dividas){

        int pontos = 0;

        if (dividas == 0) {
            pontos = 300;
        } else if (dividas > 0 && dividas <= 1000) {
            pontos = 200;
        } else if (dividas > 1000 &&  dividas <= 5000) {
            pontos = 100;
        } else {
            pontos = 0;
        }

        return pontos;
    }

    public int calcularPontosRenda(Double renda){

        int pontos = 0;

        if (renda <= 1500) {
            pontos = 100;
        } else if (renda > 1500 && renda <= 3000) {
            pontos = 200;
        } else if (renda > 3000 && renda <= 6000) {
            pontos = 300;
        } else {
            pontos = 400;
        }

        return pontos;
    }

    public int calcularPontosEmprego(EnumEmprego emprego){
        int pontos = 0;

        pontos = switch (emprego){
            case PJ -> 140;
            case CLT -> 200;
            case ESTAG -> 80;
            default -> 0;
        };

        return pontos;
    }

    public int calcularScore(Cliente cliente){
        int pontosIdade = calcularPontosIdade(cliente.getIdade());
        int pontosDividas = calcularPontosDividas(cliente.getDividas());
        int pontosRenda = calcularPontosRenda(cliente.getRenda());
        int pontosEmprego = calcularPontosEmprego(cliente.getEmprego());

        int score = pontosIdade + pontosRenda + pontosDividas + pontosEmprego;

        return score;
    }

    public AnaliseCredito realizarAnalise(Cliente cliente) {

            int score = calcularScore(cliente);

            String resultado;
            if (score <= 600) {
                resultado = "REPROVADO";
            } else {
                resultado = "APROVADO";
            }

            AnaliseCredito analise = new AnaliseCredito();
            // aqui você usa os SETTERS (do @Data) pra preencher cada campo do objeto
            analise.setScore(score);
            analise.setCliente(cliente);
            analise.setResultado(resultado);
            analise.setData_analise(LocalDateTime.now());

            return analiseCreditoRepository.save(analise);
        }

}
