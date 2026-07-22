package com.centerpark.payable.repository; import com.centerpark.payable.entity.ContaPagar; import org.junit.jupiter.api.*; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest; import org.springframework.data.domain.PageRequest; import org.springframework.test.context.ActiveProfiles; import java.math.BigDecimal; import java.time.LocalDate; import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest @ActiveProfiles("test") @DisplayName("ContaPagarRepository Test")
class ContaPagarRepositoryTest {
    @Autowired ContaPagarRepository repo;
    private ContaPagar criarBase() { return repo.save(ContaPagar.builder().tenantId(1L).fornecedor("Teste").valorTotal(BigDecimal.TEN).dataVencimento(LocalDate.now()).build()); }
    @Test void shouldCreateAndFindByUuid() { var c = criarBase(); assertThat(c.getId()).isNotNull(); assertThat(repo.findByUuid(c.getUuid())).isPresent(); }
    @Test void shouldPaginate() { criarBase(); assertThat(repo.findByTenantId(1L, PageRequest.of(0,10)).getContent()).hasSize(1); }
    @Test void shouldSoftDelete() { var c = criarBase(); c.softDelete(); repo.save(c); assertThat(repo.findByUuid(c.getUuid())).isEmpty(); }
}
