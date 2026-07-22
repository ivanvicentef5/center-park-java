package com.centerpark.manager.dto.response; import lombok.*; import java.math.BigDecimal;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DashboardResumo { BigDecimal totalAReceber, totalAPagar, saldo; long clientesEmDebito; }
