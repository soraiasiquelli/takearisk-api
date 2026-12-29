package com.soraia.takearisk.messaging;

import com.soraia.takearisk.dto.PropostaCreditoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PropostaCreditoProducer {

    private final RabbitTemplate rabbitTemplate;
    private final DirectExchange clienteExchange;

    public void publicarMensagemNovaProposta(PropostaCreditoDTO dto){
        rabbitTemplate.convertAndSend("proposta.exchange", "proposta.credito", dto);
    }



}
