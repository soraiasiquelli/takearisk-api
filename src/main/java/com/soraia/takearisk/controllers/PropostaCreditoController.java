package com.soraia.takearisk.controllers;

import com.soraia.takearisk.dto.PropostaCreditoDTO;
import com.soraia.takearisk.dto.PropostaCreditoResponseDTO;
import com.soraia.takearisk.messaging.PropostaCreditoProducer;
import com.soraia.takearisk.models.PropostaCredito;
import com.soraia.takearisk.repository.PropostaCreditoRepository;
import com.soraia.takearisk.validacao.PropostaCreditoValidator;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PropostaCreditoController {

    private final PropostaCreditoProducer propostaCreditoProducer;
    private final PropostaCreditoRepository propostaCreditoRepository;
    private final PropostaCreditoValidator propostaCreditoValidator;

    @PostMapping("/proposta-credito")
    public String criarPropostaCredito(@Valid @RequestBody PropostaCreditoDTO dto){
            propostaCreditoProducer.publicarMensagemNovaProposta(dto);
            return  "Proposta Enviada para Processamento!";



    }
    
    @GetMapping("/propostas-credito")
    public List<PropostaCreditoResponseDTO> buscarPropostaCredito(){
        return propostaCreditoRepository.findAll()
                .stream()
                .map(proposta -> new PropostaCreditoResponseDTO(
                        proposta.getId(),
                        proposta.getCliente().getId(),
                        proposta.getValorSolicitado(),
                        proposta.getQuantidadeParcelas(),
                        proposta.getRendaMensalInformada(),
                        proposta.getStatus(),
                        proposta.getDataSolicitacao()

                ))
                .toList();
    }

    @PostMapping("/propostas-credito/{id}/validar")
    public String validarProposta(@PathVariable Long id) {
        return propostaCreditoValidator.statusProposta(id);
    }



}
