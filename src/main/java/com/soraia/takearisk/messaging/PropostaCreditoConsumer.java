
package com.soraia.takearisk.messaging;

import com.soraia.takearisk.dto.PropostaCreditoDTO;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.models.PropostaCredito;
import com.soraia.takearisk.models.StatusProposta;
import com.soraia.takearisk.record.PropostaRecusadaEvent;
import com.soraia.takearisk.repository.ClienteRepository;
import com.soraia.takearisk.repository.PropostaCreditoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PropostaCreditoConsumer {

    private final PropostaCreditoRepository propostaCreditoRepository;
    private final ClienteRepository clienteRepository;

    @RabbitListener(queues = "proposta.credito")
    public void criarProposta(PropostaCreditoDTO dto) {

        System.out.println("Proposta recebida");

        Cliente cliente = clienteRepository
                .findById(dto.clienteId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Cliente não encontrado"
                        )
                );

        PropostaCredito proposta = PropostaCredito.builder()
                .cliente(cliente)
                .valorSolicitado(dto.valorSolicitado())
                .quantidadeParcelas(dto.quantidadeParcelas())
                .rendaMensalInformada(dto.rendaMensalInformada())
                .status(StatusProposta.PENDENTE)
                .build();

        PropostaCredito propostaSalva = propostaCreditoRepository.save(proposta);

        System.out.println("Proposta salca com o ID: " + propostaSalva.getId());
    }


    @RabbitListener(queues = "proposta.credito.recusada")
    public void recusarProposta(PropostaRecusadaEvent evento){

        PropostaCredito propostaCredito = propostaCreditoRepository
                .findById(evento.propostaID())
                .orElseThrow(() -> new IllegalArgumentException("Proposta não encontrada"));

        propostaCredito.setStatus(StatusProposta.REPROVADA);

        propostaCreditoRepository.save(propostaCredito);

    }
}
