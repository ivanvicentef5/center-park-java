package com.centerpark.manager.service; import com.centerpark.manager.dto.response.DashboardResumo; import com.centerpark.manager.repository.BalanceRepository; import lombok.RequiredArgsConstructor; import org.springframework.stereotype.Service; import java.math.BigDecimal;
@Service @RequiredArgsConstructor
public class DashboardService {
    private final BalanceRepository repo;
    public DashboardResumo resumo() {
        var balances = repo.findAllByOrderByClienteId();
        BigDecimal totalReceber = BigDecimal.ZERO, totalPago = BigDecimal.ZERO;
        long devedores = 0;
        for (var b : balances) {
            totalReceber = totalReceber.add(b.getTotalReceber());
            totalPago = totalPago.add(b.getTotalPago());
            if (b.getSaldo().compareTo(BigDecimal.ZERO) < 0) devedores++;
        }
        return DashboardResumo.builder().totalAReceber(totalReceber).totalAPagar(totalPago).saldo(totalPago.subtract(totalReceber)).clientesEmDebito(devedores).build();
    }
}
