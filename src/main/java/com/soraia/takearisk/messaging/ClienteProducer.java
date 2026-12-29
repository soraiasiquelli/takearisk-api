package com.soraia.takearisk.messaging;

import com.soraia.takearisk.models.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClienteProducer

{



    private final RabbitTemplate rabbitTemplate;
    private final DirectExchange clienteExchange;

    public void publicarMensagemDadosUser(Cliente cliente){

        rabbitTemplate.convertAndSend("cliente.exchange", "cliente.cadastro.fila",cliente);
    }


}
