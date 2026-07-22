package com.centerpark.manager.dto.response; import lombok.*; import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class BalanceResponse { UUID uuid; Long clienteId; BigDecimal saldo, totalReceber, totalPago; LocalDateTime ultimaAtualizacao; }
