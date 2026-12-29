package com.soraia.takearisk.controllers;

import com.soraia.takearisk.messaging.AnaliseCreditoProducer;
import com.soraia.takearisk.models.AnaliseCredito;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.repository.AnaliseCreditoRepository;
import com.soraia.takearisk.repository.ClienteRepository;
import com.soraia.takearisk.services.AnaliseCreditoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("analise_credito")
public class AnaliseCreditoController {
    private final AnaliseCreditoRepository analiseCreditoRepository;
    private final AnaliseCreditoProducer analiseCreditoProducer;
    private  final AnaliseCreditoService analiseCreditoService;
    private final ClienteRepository clienteRepository;

    @PostMapping("/{id}")
    public ResponseEntity<String> criarAnalise(@PathVariable Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow();
        analiseCreditoProducer.enviarMensagem(cliente.getId());
        return ResponseEntity.accepted()
                .body("Analise de credito solicitada com sucesso");


    }

}
