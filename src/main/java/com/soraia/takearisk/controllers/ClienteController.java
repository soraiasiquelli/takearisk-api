package com.soraia.takearisk.controllers;

import lombok.RequiredArgsConstructor;
import com.soraia.takearisk.models.Cliente;
import org.springframework.web.bind.annotation.*;
import com.soraia.takearisk.repository.ClienteRepository;

import java.util.Optional;

@RestController
@RequiredArgsConstructor()
@RequestMapping("clientes")
public class ClienteController {
    private final ClienteRepository clienteRepository;

    @PostMapping
    public Cliente criarCliente(@RequestBody Cliente cliente){
        Cliente clienteNovo = clienteRepository.save(cliente);
        return clienteNovo;
    }
    @GetMapping("/{id}")
    public Cliente buscarCliente(@PathVariable Long id){
        Cliente clienteBuscado = clienteRepository.findById(id).orElseThrow();
        return  clienteBuscado;
    }

}