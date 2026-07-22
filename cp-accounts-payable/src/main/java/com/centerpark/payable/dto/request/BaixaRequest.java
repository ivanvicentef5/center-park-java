package com.centerpark.payable.dto.request; import jakarta.validation.constraints.*; import lombok.*; import java.math.BigDecimal; import java.time.LocalDate;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class BaixaRequest {
    @NotNull LocalDate dataPagamento;
    @NotBlank String formaPagamento;
    @NotNull @Positive BigDecimal valorPago;
    String observacoes;
}
