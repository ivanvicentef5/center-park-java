package com.centerpark.receivable.service;

import com.centerpark.receivable.dto.request.BaixaRequest;
import com.centerpark.receivable.dto.request.ContaReceberRequest;
import com.centerpark.receivable.dto.response.ContaReceberResponse;
import com.centerpark.receivable.entity.ContaReceber;
import com.centerpark.receivable.enums.StatusConta;
import com.centerpark.receivable.exception.BusinessRuleException;
import com.centerpark.receivable.exception.ResourceNotFoundException;
import com.centerpark.receivable.repository.ContaReceberRepository;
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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ContaReceberService Test")
class ContaReceberServiceTest {

    @Mock private ContaReceberRepository repository;
    @InjectMocks private ContaReceberService service;

    private ContaReceber conta;
    private UUID uuid;

    @BeforeEach
    void setUp() {
        uuid = UUID.randomUUID();
        conta = ContaReceber.builder()
                .id(1L).uuid(uuid).tenantId(1L).clienteId(1L)
                .competencia("2026-07")
                .valorTotal(new BigDecimal("250.00"))
                .dataVencimento(LocalDate.of(2026, 7, 10))
                .status(StatusConta.PENDENTE)
                .build();
    }

    @Test void shouldListWithPagination() {
        when(repository.findByTenantId(anyLong(), any())).thenReturn(new PageImpl<>(List.of(conta)));
        Page<ContaReceberResponse> result = service.listar(null, null, null, PageRequest.of(0, 10));
        assertThat(result.getContent()).hasSize(1);
    }

    @Test void shouldFindByUuid() {
        when(repository.findByUuid(uuid)).thenReturn(Optional.of(conta));
        var result = service.buscarPorUuid(uuid);
        assertThat(result.getCompetencia()).isEqualTo("2026-07");
    }

    @Test void shouldThrowWhenUuidNotFound() {
        when(repository.findByUuid(any())).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.buscarPorUuid(UUID.randomUUID()))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test void shouldCreate() {
        var request = ContaReceberRequest.builder()
                .clienteId(1L).competencia("2026-08")
                .valorTotal(new BigDecimal("300.00"))
                .dataVencimento(LocalDate.of(2026, 8, 10))
                .build();
        when(repository.save(any())).thenAnswer(i -> { var c = (ContaReceber)i.getArgument(0); c.setId(2L); c.setUuid(UUID.randomUUID()); c.setStatus(StatusConta.PENDENTE); return c; });
        var result = service.criar(request);
        assertThat(result.getValorTotal()).isEqualByComparingTo(new BigDecimal("300.00"));
    }

    @Test void shouldBaixar() {
        when(repository.findByUuid(uuid)).thenReturn(Optional.of(conta));
        when(repository.save(any())).thenReturn(conta);
        var req = BaixaRequest.builder()
                .dataPagamento(LocalDate.of(2026, 7, 5))
                .formaPagamento("PIX")
                .valorPago(new BigDecimal("250.00"))
                .build();
        var result = service.baixar(uuid, req);
        assertThat(result.getStatus()).isEqualTo("PAGO");
    }

    @Test void shouldThrowWhenBaixarPaga() {
        conta.setStatus(StatusConta.PAGO);
        when(repository.findByUuid(uuid)).thenReturn(Optional.of(conta));
        var req = BaixaRequest.builder().dataPagamento(LocalDate.now()).formaPagamento("PIX").valorPago(BigDecimal.TEN).build();
        assertThatThrownBy(() -> service.baixar(uuid, req)).isInstanceOf(BusinessRuleException.class);
    }

    @Test void shouldThrowWhenBaixarCancelada() {
        conta.setStatus(StatusConta.CANCELADO);
        when(repository.findByUuid(uuid)).thenReturn(Optional.of(conta));
        var req = BaixaRequest.builder().dataPagamento(LocalDate.now()).formaPagamento("PIX").valorPago(BigDecimal.TEN).build();
        assertThatThrownBy(() -> service.baixar(uuid, req)).isInstanceOf(BusinessRuleException.class);
    }

    @Test void shouldSoftDelete() {
        when(repository.findByUuid(uuid)).thenReturn(Optional.of(conta));
        service.remover(uuid);
        verify(repository).save(conta);
        assertThat(conta.getDeletedAt()).isNotNull();
    }

    @Test void shouldThrowWhenDeletingPaga() {
        conta.setStatus(StatusConta.PAGO);
        when(repository.findByUuid(uuid)).thenReturn(Optional.of(conta));
        assertThatThrownBy(() -> service.remover(uuid)).isInstanceOf(BusinessRuleException.class);
    }
}
