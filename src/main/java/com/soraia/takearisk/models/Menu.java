package com.soraia.takearisk.models;

import com.soraia.takearisk.app.ClienteConsole;

import java.io.IOException;

public class Menu {

    public void exibirMenu() throws IOException, InterruptedException {
        System.out.println("Bem Vindo ao TakeARisk - Análise de Crédito");
        ClienteConsole clienteConsole = new ClienteConsole();

        Cliente cliente = clienteConsole.lerDadosCliente();
        Cliente clienteSalvo = clienteConsole.enviarRequisicaoCliente(cliente);

        System.out.println("Cliente cadastrado com sucesso! ID: " + clienteSalvo.getId());

        clienteConsole.perguntarSeQuerAnalise(clienteSalvo.getId());
    }
}