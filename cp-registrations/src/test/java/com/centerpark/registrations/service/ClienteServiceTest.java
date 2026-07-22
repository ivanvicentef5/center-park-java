package com.centerpark.registrations.service;

import com.centerpark.registrations.dto.request.ClienteRequest;
import com.centerpark.registrations.dto.response.ClienteResponse;
import com.centerpark.registrations.entity.Banco;
import com.centerpark.registrations.entity.Cliente;
import com.centerpark.registrations.entity.Tenant;
import com.centerpark.registrations.exception.DuplicateResourceException;
import com.centerpark.registrations.exception.ResourceNotFoundException;
import com.centerpark.registrations.repository.BancoRepository;
import com.centerpark.registrations.repository.ClienteRepository;
import com.centerpark.registrations.repository.TenantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ClienteService Test")
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private BancoRepository bancoRepository;

    @Mock
    private TenantRepository tenantRepository;

    @InjectMocks
    private ClienteService clienteService;

    private Tenant tenant;
    private Cliente cliente;
    private UUID clienteUuid;

    @BeforeEach
    void setUp() {
        clienteUuid = UUID.randomUUID();
        tenant = Tenant.builder().id(1L).nome("Test Tenant").build();
        cliente = Cliente.builder()
                .id(1L)
                .uuid(clienteUuid)
                .tenant(tenant)
                .nome("João Silva")
                .cpfCnpj("123.456.789-00")
                .vencimentoDia(5)
                .isActive(true)
                .build();
    }

    @Test
    @DisplayName("Deve listar clientes com paginação")
    void shouldListClientes() {
        when(clienteRepository.findActiveByTenantId(anyLong(), any()))
                .thenReturn(new PageImpl<>(List.of(cliente)));

        Page<ClienteResponse> result = clienteService.listarClientes(null, PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getNome()).isEqualTo("João Silva");
    }

    @Test
    @DisplayName("Deve buscar cliente por UUID")
    void shouldFindByUuid() {
        when(clienteRepository.findByUuid(clienteUuid)).thenReturn(Optional.of(cliente));

        ClienteResponse result = clienteService.buscarPorUuid(clienteUuid);

        assertThat(result.getNome()).isEqualTo("João Silva");
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar UUID inexistente")
    void shouldThrowWhenUuidNotFound() {
        when(clienteRepository.findByUuid(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clienteService.buscarPorUuid(UUID.randomUUID()))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("Deve criar cliente com sucesso")
    void shouldCreateCliente() {
        ClienteRequest request = ClienteRequest.builder()
                .nome("Maria Souza")
                .cpfCnpj("987.654.321-00")
                .email("maria@email.com")
                .vencimentoDia(10)
                .build();

        when(clienteRepository.existsByTenantIdAndCpfCnpj(anyLong(), any())).thenReturn(false);
        when(tenantRepository.findById(anyLong())).thenReturn(Optional.of(tenant));
        when(clienteRepository.save(any())).thenAnswer(i -> {
            Cliente c = i.getArgument(0);
            c.setId(2L);
            c.setUuid(UUID.randomUUID());
            return c;
        });

        ClienteResponse result = clienteService.criarCliente(request);

        assertThat(result.getNome()).isEqualTo("Maria Souza");
        verify(clienteRepository).save(any());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar cliente com CPF duplicado")
    void shouldThrowWhenDuplicateCpf() {
        ClienteRequest request = ClienteRequest.builder()
                .nome("Maria Souza")
                .cpfCnpj("123.456.789-00")
                .vencimentoDia(10)
                .build();

        when(clienteRepository.existsByTenantIdAndCpfCnpj(anyLong(), any())).thenReturn(true);

        assertThatThrownBy(() -> clienteService.criarCliente(request))
                .isInstanceOf(DuplicateResourceException.class);
    }

    @Test
    @DisplayName("Deve criar cliente com vínculo de bancos")
    void shouldCreateClienteWithBancos() {
        Banco banco = Banco.builder().id(1L).codigoBanco("001").nome("Banco do Brasil").build();
        ClienteRequest request = ClienteRequest.builder()
                .nome("Maria Souza")
                .cpfCnpj("987.654.321-00")
                .vencimentoDia(10)
                .bancoIds(Set.of(1L))
                .build();

        when(clienteRepository.existsByTenantIdAndCpfCnpj(anyLong(), any())).thenReturn(false);
        when(tenantRepository.findById(anyLong())).thenReturn(Optional.of(tenant));
        when(bancoRepository.findById(1L)).thenReturn(Optional.of(banco));
        when(clienteRepository.save(any())).thenAnswer(i -> {
            Cliente c = i.getArgument(0);
            c.setId(2L);
            c.setUuid(UUID.randomUUID());
            return c;
        });

        ClienteResponse result = clienteService.criarCliente(request);

        assertThat(result.getNome()).isEqualTo("Maria Souza");
        verify(bancoRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve remover cliente com soft delete")
    void shouldSoftDeleteCliente() {
        when(clienteRepository.findByUuid(clienteUuid)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any())).thenReturn(cliente);

        clienteService.removerCliente(clienteUuid);

        assertThat(cliente.getDeletedAt()).isNotNull();
        verify(clienteRepository).save(cliente);
    }
}
