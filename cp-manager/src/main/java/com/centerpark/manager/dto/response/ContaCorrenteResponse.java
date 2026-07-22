package com.centerpark.manager.dto.response; import lombok.*; import java.math.BigDecimal; import java.time.*; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ContaCorrenteResponse { Long id; UUID uuid; Long clienteId; String tipo; BigDecimal valor, saldoAnterior, saldoAtual; String formaPagamento, descricao, documentoReferencia; LocalDate dataMovimento; LocalDateTime createdAt; }
