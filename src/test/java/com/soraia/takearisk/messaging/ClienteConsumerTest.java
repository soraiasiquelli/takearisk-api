package com.soraia.takearisk.messaging;

import com.soraia.takearisk.config.RabbitMQConfig;
import com.soraia.takearisk.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ClienteConsumerTest {

    @InjectMocks
    ClienteConsumer clienteConsumer;

    @Mock
    ClienteRepository clienteRepository;

    @Mock
    RabbitTemplate rabbitTemplate;


    @Test
    public void buscarClientesNaoExistente(){

        //Arranje
        Long id= 65L;
        String idChamada = "65";
        when(clienteRepository.findById(id)).thenReturn(Optional.empty());
        //Act
        clienteConsumer.buscarCliente(idChamada);

        //Assert

        verify(rabbitTemplate).convertAndSend("cliente.exchange",
                "cliente.busca.erro",
                idChamada);


    }


}