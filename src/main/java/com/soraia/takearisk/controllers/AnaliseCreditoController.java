package com.soraia.takearisk.controllers;

import com.soraia.takearisk.models.AnaliseCredito;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.repository.AnaliseCreditoRepository;
import com.soraia.takearisk.repository.ClienteRepository;
import com.soraia.takearisk.services.AnaliseCreditoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("analise_credito")
public class AnaliseCreditoController {
    private final AnaliseCreditoRepository analiseCreditoRepository;
    private  final AnaliseCreditoService analiseCreditoService;
    private final ClienteRepository clienteRepository;

    @PostMapping("/{id}")
    public AnaliseCredito criarAnalise(@PathVariable Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow();
        return  analiseCreditoService.realizarAnalise(cliente);


    }

}
