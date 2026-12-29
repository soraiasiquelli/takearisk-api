package com.soraia.takearisk.validacao;

import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.models.EnumEmprego;
import com.soraia.takearisk.models.PropostaCredito;
import com.soraia.takearisk.models.StatusProposta;
import com.soraia.takearisk.repository.PropostaCreditoRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PropostaCreditoValidatorTest {

    @Mock
    private PropostaCreditoRepository propostaCreditoRepository;

    @InjectMocks
    private PropostaCreditoValidator propostaCreditoValidator;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Test
    public void validarRendaInsuficiente(){


        //Arranje
        Cliente cliente = new Cliente();
        cliente.setNome("Vannessa");
        cliente.setDividas(BigDecimal.valueOf((double) 2000L));
        cliente.setRenda(BigDecimal.valueOf(3000));
        cliente.setEmprego(EnumEmprego.CLT);

        PropostaCredito propostaCredito = new PropostaCredito();
        propostaCredito.setId(1L);
        propostaCredito.setValorSolicitado(BigDecimal.valueOf(10000));
        propostaCredito.setQuantidadeParcelas(10);
        propostaCredito.setStatus(StatusProposta.valueOf("PENDENTE"));
        propostaCredito.setRendaMensalInformada(cliente.getRenda());
        propostaCredito.setDataSolicitacao(LocalDateTime.now());


        when(propostaCreditoRepository.findById(1L))
                .thenReturn(Optional.of(propostaCredito));

        //Act

        String response = propostaCreditoValidator.statusProposta(1L);

        //Assert

        Assertions.assertEquals("Proposta Recusada: renda insuficiente", response);


    }

}