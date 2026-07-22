package com.centerpark.payable.dto.response; import lombok.*; import java.math.BigDecimal; import java.time.*; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ContaPagarResponse { Long id; UUID uuid; Long tenantId; String fornecedor, descricao, categoria; BigDecimal valorTotal, valorPago; LocalDate dataVencimento, dataPagamento; String status, formaPagamento, observacoes; Boolean isActive; LocalDateTime createdAt, updatedAt; }
