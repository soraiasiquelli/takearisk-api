package com.soraia.takearisk.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PropostaCreditoDTO(
        @NotNull(message = "O cliente é obrigatório")
        Long clienteId,

        @NotNull(message = "O valor é obrigatório")
        @DecimalMin(
                value = "0.01",
                message = "O valor deve ser maior que zero"
        )
        BigDecimal valorSolicitado,

        @NotNull(message = "A quantidade de parcelas é obrigatória")
        @Min(value = 1, message = "Mínimo de 1 parcela")
        @Max(value = 120, message = "Máximo de 120 parcelas")
        Integer quantidadeParcelas,

        @NotNull(message = "A renda mensal é obrigatória")
        @DecimalMin(
                value = "0.01",
                message = "A renda deve ser maior que zero"
        )
        BigDecimal rendaMensalInformada


) {
}
