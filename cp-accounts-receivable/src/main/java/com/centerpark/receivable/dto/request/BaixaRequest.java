package com.centerpark.receivable.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class BaixaRequest {
    @NotNull(message = "Data de pagamento é obrigatória")
    private LocalDate dataPagamento;

    @NotNull(message = "Forma de pagamento é obrigatória")
    private String formaPagamento;

    @NotNull @Positive(message = "Valor pago deve ser positivo")
    private BigDecimal valorPago;

    private String observacoes;
}
