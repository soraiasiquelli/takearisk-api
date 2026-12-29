package com.soraia.takearisk.validacao;

import com.soraia.takearisk.dto.PropostaCreditoDTO;
import com.soraia.takearisk.models.PropostaCredito;
import com.soraia.takearisk.record.PropostaRecusadaEvent;
import com.soraia.takearisk.repository.PropostaCreditoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
@RequiredArgsConstructor
public class PropostaCreditoValidator {

    private final RabbitTemplate rabbitTemplate;
    private final PropostaCreditoRepository propostaCreditoRepository;

    public String statusProposta(Long propostaId){
        PropostaCredito proposta = propostaCreditoRepository
                .findById(propostaId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Proposta não encontrada")
                );

        BigDecimal valorParcela = proposta.getValorSolicitado()
                .divide(
                        BigDecimal.valueOf(proposta.getQuantidadeParcelas()),
                        2,
                        RoundingMode.HALF_UP
                );

        BigDecimal limiteRenda = proposta.getRendaMensalInformada()
                .multiply(new BigDecimal("0.30"));

        if(valorParcela.compareTo(limiteRenda) > 0){

            PropostaRecusadaEvent propostaRecusadaEvent = new PropostaRecusadaEvent(
                    proposta.getId(),
                    "Renda insuficiente"
            );
            rabbitTemplate.convertAndSend("proposta.recusada.exchange", "proposta.credito.recusada", propostaRecusadaEvent);
            return "Proposta Recusada: renda insuficiente";
        }

        return "Proposta Aceita";

    }

}
