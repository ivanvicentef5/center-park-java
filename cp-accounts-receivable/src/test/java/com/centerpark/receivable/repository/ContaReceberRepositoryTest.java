package com.centerpark.receivable.repository;

import com.centerpark.receivable.entity.ContaReceber;
import com.centerpark.receivable.enums.StatusConta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("ContaReceberRepository Test")
class ContaReceberRepositoryTest {

    @Autowired
    private ContaReceberRepository repository;

    private ContaReceber conta;

    @BeforeEach
    void setUp() {
        conta = ContaReceber.builder()
                .tenantId(1L).clienteId(1L)
                .competencia("2026-07")
                .valorTotal(new BigDecimal("250.00"))
                .dataVencimento(LocalDate.of(2026, 7, 10))
                .build();
    }

    @Test
    void shouldCreateAndFindByUuid() {
        var saved = repository.save(conta);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getUuid()).isNotNull();

        Optional<ContaReceber> found = repository.findByUuid(saved.getUuid());
        assertThat(found).isPresent();
        assertThat(found.get().getCompetencia()).isEqualTo("2026-07");
    }

    @Test
    void shouldPaginateByTenant() {
        repository.save(conta);
        var page = repository.findByTenantId(1L, PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    void shouldFilterByCliente() {
        repository.save(conta);
        var page = repository.findByTenantIdAndClienteId(1L, 1L, PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    void shouldFilterByStatus() {
        repository.save(conta);
        var page = repository.findByTenantIdAndStatus(1L, StatusConta.PENDENTE, PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    void shouldFilterByCompetencia() {
        repository.save(conta);
        var page = repository.findByTenantIdAndCompetencia(1L, "2026-07", PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    void shouldApplySoftDelete() {
        var saved = repository.save(conta);
        saved.softDelete();
        repository.save(saved);

        Optional<ContaReceber> found = repository.findByUuid(saved.getUuid());
        assertThat(found).isEmpty();
    }
}
