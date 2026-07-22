package com.centerpark.manager.repository; import com.centerpark.manager.entity.Balance; import org.junit.jupiter.api.*; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest; import org.springframework.test.context.ActiveProfiles; import java.math.BigDecimal; import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest @ActiveProfiles("test") @DisplayName("BalanceRepository Test")
class BalanceRepositoryTest {
    @Autowired BalanceRepository repo;
    @Test void shouldCreateAndFindByCliente() { var b = repo.save(Balance.builder().tenantId(1L).clienteId(1L).saldo(new BigDecimal("100")).build()); assertThat(repo.findByClienteId(1L)).isPresent(); }
}
