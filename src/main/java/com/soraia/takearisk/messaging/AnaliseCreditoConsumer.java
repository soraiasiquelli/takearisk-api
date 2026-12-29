package com.soraia.takearisk.messaging;

import com.soraia.takearisk.models.AnaliseCredito;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.repository.ClienteRepository;
import com.soraia.takearisk.services.AnaliseCreditoService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AnaliseCreditoConsumer {


    private final AnaliseCreditoService analiseCreditoService;
    private final ClienteRepository clienteRepository;

    public AnaliseCreditoConsumer(AnaliseCreditoService analiseCreditoService, ClienteRepository clienteRepository) {
        this.analiseCreditoService = analiseCreditoService;
        this.clienteRepository = clienteRepository;
    }

    @RabbitListener(queues = "analise.credito.queue")
    public void receberMensagem(String clientId){

        Long id = Long.valueOf(clientId);
        Cliente cliente = clienteRepository.findById(id).orElseThrow();

        AnaliseCredito analise = analiseCreditoService.realizarAnalise(cliente);

        System.out.println("Analise feita: " + analise);
    }
}
