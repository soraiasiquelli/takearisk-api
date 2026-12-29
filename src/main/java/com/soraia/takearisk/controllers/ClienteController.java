package com.soraia.takearisk.controllers;

import com.soraia.takearisk.messaging.ClienteProducer;
import com.soraia.takearisk.validacao.ClienteValidator;
import lombok.RequiredArgsConstructor;
import com.soraia.takearisk.models.Cliente;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.soraia.takearisk.repository.ClienteRepository;

import java.util.Optional;

@RestController
@RequiredArgsConstructor()
@RequestMapping("clientes")
public class ClienteController {
    private final ClienteRepository clienteRepository;
    private final ClienteProducer clienteProducer;
    private final RabbitTemplate rabbitTemplate;

    @PostMapping
    public ResponseEntity<String > criarCliente(@RequestBody Cliente cliente){

        String response = ClienteValidator.validarCliente(cliente);
        if("OK".equals(response)){
            clienteProducer.publicarMensagemDadosUser(cliente);
            return ResponseEntity.accepted()
                    .body("Usuario cadastrado com sucesso");
        }else{
            return ResponseEntity.badRequest()
                    .body("Dados invalidos para criação do usuario");
        }

    }
    @PostMapping("/{id}/solicitar-busca")
    public ResponseEntity<String> solicitarBusca(@PathVariable Long id) {

        rabbitTemplate.convertAndSend(
                "cliente.exchange",
                "cliente.busca",
                id.toString()
        );

        return ResponseEntity.accepted()
                .body("Busca enviada para o RabbitMQ");
    }


}