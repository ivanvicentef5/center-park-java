package com.centerpark.registrations.repository;

import com.centerpark.registrations.entity.Cliente;
import com.centerpark.registrations.entity.Tenant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("ClienteRepository Test")
class ClienteRepositoryTest {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private TenantRepository tenantRepository;

    private Tenant tenant;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        tenant = tenantRepository.save(Tenant.builder()
                .nome("Test Tenant")
                .build());

        cliente = Cliente.builder()
                .tenant(tenant)
                .nome("João Silva")
                .cpfCnpj("123.456.789-00")
                .email("joao@email.com")
                .telefone("11999999999")
                .placaVeiculo("ABC-1234")
                .vencimentoDia(5)
                .build();
    }

    @Test
    @DisplayName("Deve criar e encontrar cliente por UUID")
    void shouldCreateAndFindByUuid() {
        var saved = clienteRepository.save(cliente);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getUuid()).isNotNull();

        Optional<Cliente> found = clienteRepository.findByUuid(saved.getUuid());
        assertThat(found).isPresent();
        assertThat(found.get().getNome()).isEqualTo("João Silva");
    }

    @Test
    @DisplayName("Deve encontrar cliente por tenantId e CPF/CNPJ")
    void shouldFindByTenantIdAndCpfCnpj() {
        clienteRepository.save(cliente);

        Optional<Cliente> found = clienteRepository.findByTenantIdAndCpfCnpj(
                tenant.getId(), "123.456.789-00");
        assertThat(found).isPresent();
    }

    @Test
    @DisplayName("Deve listar clientes ativos com paginação")
    void shouldListActiveClientsWithPagination() {
        clienteRepository.save(cliente);

        Page<Cliente> page = clienteRepository.findActiveByTenantId(tenant.getId(), PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
        assertThat(page.getTotalElements()).isEqualTo(1);
    }

    @Test
    @DisplayName("Deve buscar clientes por nome contendo")
    void shouldSearchByNome() {
        clienteRepository.save(cliente);

        Page<Cliente> page = clienteRepository.findByTenantIdAndNomeContainingIgnoreCase(
                tenant.getId(), "joão", PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    @DisplayName("Soft delete deve impedir busca por UUID (SQLRestriction)")
    void shouldSoftDeleteCliente() {
        var saved = clienteRepository.save(cliente);
        saved.softDelete();
        clienteRepository.save(saved);

        // findByUuid usa JPQL que respeita @SQLRestriction
        Optional<Cliente> found = clienteRepository.findByUuid(saved.getUuid());
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Deve verificar existência por CPF/CNPJ")
    void shouldCheckExistenceByCpfCnpj() {
        clienteRepository.save(cliente);

        boolean exists = clienteRepository.existsByTenantIdAndCpfCnpj(tenant.getId(), "123.456.789-00");
        assertThat(exists).isTrue();

        boolean notExists = clienteRepository.existsByTenantIdAndCpfCnpj(tenant.getId(), "000.000.000-00");
        assertThat(notExists).isFalse();
    }
}
