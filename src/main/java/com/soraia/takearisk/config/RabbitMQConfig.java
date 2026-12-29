package com.soraia.takearisk.config;

import com.soraia.takearisk.models.Cliente;
import io.swagger.v3.core.util.Json;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.ApplicationRunner;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;

@Configuration
public class RabbitMQConfig {

    @Bean
    //Cria a fila de erros
    public Queue filaAnaliseCreditoDLQ(){
        return new Queue("analise.credito.dlq", true);
    }

    @Bean
    public Queue filaAnaliseCredito() {
        return QueueBuilder
                .durable("analise.credito.queue") //Qual fila vamos criar
                .deadLetterExchange("analise.credito.dlx") //qual exchange utilizar
                .deadLetterRoutingKey("analise.credito.erro") //Com base nessa 
                .build();
    }

    @Bean
    public  Queue filaCliente(){
        return new Queue("cliente.cadastro.fila", true);
    }

    @Bean
    public JacksonJsonMessageConverter conversor(){
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public DirectExchange redirecionarErros(){
        return new DirectExchange("analise.credito.dlx");
    }

    @Bean
    public Binding bindingDLQ(
            Queue filaAnaliseCreditoDLQ,
           @Qualifier("redirecionarErros") DirectExchange deadLetterExchange) {

        return BindingBuilder
                .bind(filaAnaliseCreditoDLQ)
                .to(deadLetterExchange)
                .with("analise.credito.erro");
    }

    //Exchange Cliente

    @Bean
    public DirectExchange clienteExchange(){
        return new DirectExchange("cliente.exchange");
    }

    @Bean
    public Binding bindingCliente(Queue filaCliente, @Qualifier("clienteExchange") DirectExchange clienteExchange){
            return  BindingBuilder
                    .bind(filaCliente)
                    .to(clienteExchange)
                    .with("cliente.cadastro.fila");
    }



    //Criar fila para busca de clientes

    @Bean
    public Queue filaBuscaCliente() {
        return QueueBuilder
                .durable("cliente.busca.fila")
                .deadLetterExchange("cliente.dlx")
                .deadLetterRoutingKey("cliente.busca.erro")
                .build();
    }

    @Bean
    public Binding bindingBuscaCliente(
            @Qualifier("filaBuscaCliente") Queue filaBuscaCliente,
            @Qualifier("clienteExchange") DirectExchange clienteExchange
    ){
        return BindingBuilder
                .bind(filaBuscaCliente)
                .to(clienteExchange)
                .with("cliente.busca"); //ver quando tem essa chave
    }

    //Criando fila de busca - erros

    @Bean
    public Queue filaBuscaClienteErro(){
        return new Queue("cliente.busca.erro", true);
    }

    @Bean
    public Binding bindingDirecionarErroBuscaCliente(
            @Qualifier("filaBuscaClienteErro") Queue filaBuscaClienteErro,
            @Qualifier("clienteExchange") DirectExchange clienteExchange
    ){
        return BindingBuilder
                .bind(filaBuscaClienteErro)
                .to(clienteExchange)
                .with("cliente.busca.erro");
    }

    //DLQ Automatico

    @Bean
    public DirectExchange clientDeadLetterExchange(){
        return new DirectExchange("cliente.dlx");
    }

    @Bean
    public Binding bindingClienteDLQ(
            @Qualifier("filaBuscaClienteErro") Queue filaBuscaClienteErro,
            @Qualifier("clientDeadLetterExchange") DirectExchange clientDeadLetterExchange
            ){
        return BindingBuilder
                .bind(filaBuscaClienteErro)
                .to(clientDeadLetterExchange)
                .with("cliente.busca.erro");
    }


        //Cria fila de propostas

        @Bean
        public Queue filaProposta(){
            return new Queue("proposta.credito", true);
        }
        //Exchange proposta

        @Bean
        public DirectExchange propostaExchange(){
            return new DirectExchange("proposta.exchange");
        }

        @Bean
        public Binding bindingProposta(Queue filaProposta, @Qualifier("propostaExchange") DirectExchange propostaExchange){
            return  BindingBuilder
                    .bind(filaProposta)
                    .to(propostaExchange)
                    .with("proposta.credito");
        }

        //Fila de propostas recusadas

        @Bean
        public Queue filaPropostaRecusada (){
            return new Queue("proposta.credito.recusada", true);
     }

        //Excnhage

    @Bean
        public  DirectExchange propostaRecusadaExchange(){
        return new DirectExchange("proposta.recusada.exchange");
        }

        @Bean
        //Binding Proposta Recusada
        public Binding bindingPropostaRecusada(Queue filaPropostaRecusada, @Qualifier("propostaRecusadaExchange") DirectExchange propostaRecusadaExchange){
        return BindingBuilder
                .bind(filaPropostaRecusada)
                .to(propostaRecusadaExchange)
                .with("proposta.credito.recusada");
        }


}
