package com.centerpark.receivable.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ContaReceberRequest {
    @NotNull(message = "Cliente é obrigatório")
    private Long clienteId;

    @NotBlank(message = "Competência é obrigatória")
    private String competencia;

    @NotNull @Positive(message = "Valor total deve ser positivo")
    private BigDecimal valorTotal;

    @NotNull(message = "Data de vencimento é obrigatória")
    private LocalDate dataVencimento;

    private String observacoes;
}
