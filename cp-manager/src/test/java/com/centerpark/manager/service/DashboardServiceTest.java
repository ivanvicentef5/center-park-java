package com.centerpark.manager.service; import com.centerpark.manager.dto.response.DashboardResumo; import com.centerpark.manager.entity.Balance; import com.centerpark.manager.repository.BalanceRepository; import org.junit.jupiter.api.*; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import java.math.BigDecimal; import java.util.List; import static org.assertj.core.api.Assertions.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class) @DisplayName("DashboardService Test")
class DashboardServiceTest {
    @Mock BalanceRepository repo; @InjectMocks DashboardService service;
    @Test void shouldReturnResumo() { when(repo.findAllByOrderByClienteId()).thenReturn(List.of(Balance.builder().totalReceber(new BigDecimal("500")).totalPago(new BigDecimal("300")).saldo(new BigDecimal("-200")).build())); var r = service.resumo(); assertThat(r.getTotalAReceber()).isEqualByComparingTo(new BigDecimal("500")); assertThat(r.getClientesEmDebito()).isEqualTo(1); }
}
