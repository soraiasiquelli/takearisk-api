package com.soraia.takearisk.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.models.AnaliseCredito;
import com.soraia.takearisk.models.EnumEmprego;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Objects;
import java.util.Scanner;

public class ClienteConsole {

    Scanner leitura = new Scanner(System.in);
    ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    HttpClient httpClient = HttpClient.newHttpClient();


    public Cliente lerDadosCliente() {
        Cliente cliente = new Cliente();

        System.out.println("Digite o nome do cliente:");
        cliente.setNome(leitura.nextLine());

        System.out.println("Digite a idade do cliente:");
        cliente.setIdade(Integer.parseInt(leitura.nextLine()));

        System.out.println("Digite a renda do cliente:");
        cliente.setRenda(new BigDecimal(leitura.nextLine()));

        System.out.println("Digite o total de dívidas do cliente:");
        cliente.setDividas(new BigDecimal(leitura.nextLine()));

        System.out.println("Digite o tipo de emprego (CLT, PJ, ESTAG):");
        String tipoEmprego = leitura.nextLine();
        cliente.setEmprego(EnumEmprego.valueOf(tipoEmprego.toUpperCase()));

        return cliente;
    }


    public Cliente enviarRequisicaoCliente(Cliente cliente) throws IOException, InterruptedException {
        String json = mapper.writeValueAsString(cliente);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/clientes"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> resposta = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(resposta.body(), Cliente.class);
    }

    public AnaliseCredito enviarRequisicaoAnalise(Long clienteId) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/analise_credito/" + clienteId))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> resposta = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(resposta.body(), AnaliseCredito.class);
    }

    public void perguntarSeQuerAnalise(Long clienteId) throws IOException, InterruptedException {
        System.out.println("Deseja criar uma análise de crédito? (sim/nao)");
        String resposta = leitura.nextLine();

        if (Objects.equals(resposta, "sim")) {
            AnaliseCredito analise = enviarRequisicaoAnalise(clienteId);
            System.out.println("Análise concluída! Score: " + analise.getScore() + " | Resultado: " + analise.getResultado());
        } else {
            System.out.println("Finalizado");
        }
    }
}