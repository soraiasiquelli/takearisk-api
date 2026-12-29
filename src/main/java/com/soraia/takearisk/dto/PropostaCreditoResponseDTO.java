package com.soraia.takearisk.dto;

import com.soraia.takearisk.models.StatusProposta;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PropostaCreditoResponseDTO (
        Long id,
        Long clienteId,
        BigDecimal valorSolicitado,
        Integer quantidadeParcelas,
        BigDecimal rendaMensalInformada, StatusProposta status,
        LocalDateTime dataSolicitacao
){
}
