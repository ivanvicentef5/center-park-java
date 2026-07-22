package com.centerpark.payable.dto.request; import jakarta.validation.constraints.*; import lombok.*; import java.math.BigDecimal; import java.time.LocalDate;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ContaPagarRequest {
    @NotBlank String fornecedor; String descricao, categoria;
    @NotNull @Positive BigDecimal valorTotal;
    @NotNull LocalDate dataVencimento;
    String observacoes;
}
