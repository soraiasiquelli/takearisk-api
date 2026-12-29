package com.soraia.takearisk.messaging;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Component
@RequiredArgsConstructor
public class AnaliseCreditoProducer {

    private final RabbitTemplate rabbitTemplate;

    public void enviarMensagem(Long clientId){
        //Fila de destino e o que vamos enviar
        rabbitTemplate.convertAndSend("analise.credito.queue", clientId.toString());
    }

}
