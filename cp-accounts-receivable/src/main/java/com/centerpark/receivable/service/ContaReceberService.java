package com.centerpark.receivable.service;

import com.centerpark.receivable.dto.request.BaixaRequest;
import com.centerpark.receivable.dto.request.ContaReceberRequest;
import com.centerpark.receivable.dto.response.ContaReceberResponse;
import com.centerpark.receivable.entity.ContaReceber;
import com.centerpark.receivable.enums.FormaPagamento;
import com.centerpark.receivable.enums.StatusConta;
import com.centerpark.receivable.exception.BusinessRuleException;
import com.centerpark.receivable.exception.ResourceNotFoundException;
import com.centerpark.receivable.repository.ContaReceberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContaReceberService {

    private static final Long DEFAULT_TENANT_ID = 1L;
    private final ContaReceberRepository repository;

    public Page<ContaReceberResponse> listar(Long clienteId, String status, String competencia, Pageable pageable) {
        Page<ContaReceber> page;
        if (clienteId != null) {
            page = repository.findByTenantIdAndClienteId(DEFAULT_TENANT_ID, clienteId, pageable);
        } else if (status != null) {
            page = repository.findByTenantIdAndStatus(DEFAULT_TENANT_ID, StatusConta.valueOf(status), pageable);
        } else if (competencia != null) {
            page = repository.findByTenantIdAndCompetencia(DEFAULT_TENANT_ID, competencia, pageable);
        } else {
            page = repository.findByTenantId(DEFAULT_TENANT_ID, pageable);
        }
        return page.map(this::toResponse);
    }

    public ContaReceberResponse buscarPorUuid(UUID uuid) {
        return toResponse(repository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("ContaReceber", "uuid", uuid)));
    }

    @Transactional
    public ContaReceberResponse criar(ContaReceberRequest request) {
        ContaReceber conta = ContaReceber.builder()
                .tenantId(DEFAULT_TENANT_ID)
                .clienteId(request.getClienteId())
                .competencia(request.getCompetencia())
                .valorTotal(request.getValorTotal())
                .dataVencimento(request.getDataVencimento())
                .observacoes(request.getObservacoes())
                .build();
        conta = repository.save(conta);
        log.info("ContaReceber criada: uuid={}, cliente={}, competencia={}", conta.getUuid(), request.getClienteId(), request.getCompetencia());
        return toResponse(conta);
    }

    @Transactional
    public ContaReceberResponse baixar(UUID uuid, BaixaRequest request) {
        ContaReceber conta = repository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("ContaReceber", "uuid", uuid));

        if (conta.getStatus() == StatusConta.PAGO) {
            throw new BusinessRuleException("Conta já está paga", "already_paid");
        }
        if (conta.getStatus() == StatusConta.CANCELADO) {
            throw new BusinessRuleException("Conta cancelada não pode ser baixada", "cancelled");
        }

        FormaPagamento forma;
        try { forma = FormaPagamento.valueOf(request.getFormaPagamento()); }
        catch (IllegalArgumentException e) {
            throw new BusinessRuleException("Forma de pagamento inválida: " + request.getFormaPagamento(), "invalid_payment_method");
        }

        conta.baixar(request.getDataPagamento(), forma, request.getValorPago());
        if (request.getObservacoes() != null) conta.setObservacoes(request.getObservacoes());
        conta = repository.save(conta);
        log.info("ContaReceber baixada: uuid={}, status={}, valorPago={}", conta.getUuid(), conta.getStatus(), request.getValorPago());
        return toResponse(conta);
    }

    @Transactional
    public void remover(UUID uuid) {
        ContaReceber conta = repository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("ContaReceber", "uuid", uuid));
        if (conta.getStatus() == StatusConta.PAGO) {
            throw new BusinessRuleException("Conta paga não pode ser removida", "cannot_delete_paid");
        }
        conta.softDelete();
        repository.save(conta);
        log.info("ContaReceber removida: uuid={}", uuid);
    }

    private ContaReceberResponse toResponse(ContaReceber c) {
        return ContaReceberResponse.builder()
                .id(c.getId()).uuid(c.getUuid()).tenantId(c.getTenantId())
                .clienteId(c.getClienteId()).competencia(c.getCompetencia())
                .valorTotal(c.getValorTotal()).valorPago(c.getValorPago())
                .dataVencimento(c.getDataVencimento()).dataPagamento(c.getDataPagamento())
                .status(c.getStatus().name()).formaPagamento(c.getFormaPagamento() != null ? c.getFormaPagamento().name() : null)
                .observacoes(c.getObservacoes()).isActive(c.getIsActive())
                .createdAt(c.getCreatedAt()).updatedAt(c.getUpdatedAt()).build();
    }
}
