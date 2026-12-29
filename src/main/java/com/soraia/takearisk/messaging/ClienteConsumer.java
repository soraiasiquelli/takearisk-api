package com.soraia.takearisk.messaging;

import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.repository.ClienteRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Component
public class ClienteConsumer {

    private final ClienteRepository clienteRepository;
    private final RabbitTemplate rabbitTemplate;

    public ClienteConsumer(ClienteRepository clienteRepository, RabbitTemplate rabbitTemplate) {
        this.clienteRepository = clienteRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "cliente.cadastro.fila")
    public void lerMensagem(Cliente cliente){
        clienteRepository.save(cliente);
    }

    @RabbitListener(queues = "cliente.busca.fila")
    public void buscarCliente(String mensagem) {

        System.out.println("Mensagem recebida: " + mensagem);

        Long id = Long.parseLong(mensagem);

        Optional<Cliente> clienteBuscado =
                clienteRepository.findById(id);

        if (clienteBuscado.isEmpty()) {

            System.out.println("Cliente não encontrado: " + id);

            rabbitTemplate.convertAndSend(
                    "cliente.exchange",
                    "cliente.busca.erro",
                    id.toString()
            );
        }
    }

}
