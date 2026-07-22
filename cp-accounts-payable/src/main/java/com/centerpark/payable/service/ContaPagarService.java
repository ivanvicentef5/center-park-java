package com.centerpark.payable.service; import com.centerpark.payable.dto.request.*; import com.centerpark.payable.dto.response.ContaPagarResponse; import com.centerpark.payable.entity.ContaPagar; import com.centerpark.payable.enums.*; import com.centerpark.payable.exception.*; import com.centerpark.payable.repository.ContaPagarRepository; import lombok.RequiredArgsConstructor; import lombok.extern.slf4j.Slf4j; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.UUID;
@Slf4j @Service @RequiredArgsConstructor
public class ContaPagarService {
    private static final Long TENANT_ID = 1L;
    private final ContaPagarRepository repo;
    public Page<ContaPagarResponse> listar(String fornecedor, String status, String categoria, Pageable p) {
        Page<ContaPagar> page;
        if (fornecedor != null) page = repo.findByTenantIdAndFornecedorContainingIgnoreCase(TENANT_ID, fornecedor, p);
        else if (status != null) page = repo.findByTenantIdAndStatus(TENANT_ID, StatusConta.valueOf(status), p);
        else if (categoria != null) page = repo.findByTenantIdAndCategoria(TENANT_ID, categoria, p);
        else page = repo.findByTenantId(TENANT_ID, p);
        return page.map(this::toResponse);
    }
    public ContaPagarResponse buscar(UUID uuid) { return toResponse(repo.findByUuid(uuid).orElseThrow(() -> new ResourceNotFoundException("ContaPagar", "uuid", uuid))); }
    @Transactional public ContaPagarResponse criar(ContaPagarRequest req) {
        ContaPagar c = ContaPagar.builder().tenantId(TENANT_ID).fornecedor(req.getFornecedor()).descricao(req.getDescricao()).categoria(req.getCategoria()).valorTotal(req.getValorTotal()).dataVencimento(req.getDataVencimento()).observacoes(req.getObservacoes()).build();
        c = repo.save(c); log.info("ContaPagar criada: uuid={}, fornecedor={}", c.getUuid(), req.getFornecedor()); return toResponse(c);
    }
    @Transactional public ContaPagarResponse baixar(UUID uuid, BaixaRequest req) {
        ContaPagar c = repo.findByUuid(uuid).orElseThrow(() -> new ResourceNotFoundException("ContaPagar", "uuid", uuid));
        if (c.getStatus() == StatusConta.PAGO) throw new BusinessRuleException("Conta já paga", "already_paid");
        if (c.getStatus() == StatusConta.CANCELADO) throw new BusinessRuleException("Conta cancelada", "cancelled");
        FormaPagamento forma; try { forma = FormaPagamento.valueOf(req.getFormaPagamento()); } catch (IllegalArgumentException e) { throw new BusinessRuleException("Forma inválida", "invalid_payment"); }
        c.baixar(req.getDataPagamento(), forma, req.getValorPago());
        if (req.getObservacoes() != null) c.setObservacoes(req.getObservacoes());
        c = repo.save(c); log.info("ContaPagar baixada: uuid={}, status={}, pago={}", c.getUuid(), c.getStatus(), req.getValorPago()); return toResponse(c);
    }
    @Transactional public void remover(UUID uuid) {
        ContaPagar c = repo.findByUuid(uuid).orElseThrow(() -> new ResourceNotFoundException("ContaPagar", "uuid", uuid));
        if (c.getStatus() == StatusConta.PAGO) throw new BusinessRuleException("Conta paga não pode ser removida", "cannot_delete_paid");
        c.softDelete(); repo.save(c);
    }
    private ContaPagarResponse toResponse(ContaPagar c) {
        return ContaPagarResponse.builder().id(c.getId()).uuid(c.getUuid()).tenantId(c.getTenantId()).fornecedor(c.getFornecedor()).descricao(c.getDescricao()).categoria(c.getCategoria()).valorTotal(c.getValorTotal()).valorPago(c.getValorPago()).dataVencimento(c.getDataVencimento()).dataPagamento(c.getDataPagamento()).status(c.getStatus().name()).formaPagamento(c.getFormaPagamento()!=null?c.getFormaPagamento().name():null).observacoes(c.getObservacoes()).isActive(c.getIsActive()).createdAt(c.getCreatedAt()).updatedAt(c.getUpdatedAt()).build();
    }
}
