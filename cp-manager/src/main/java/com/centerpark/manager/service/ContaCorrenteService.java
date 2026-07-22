package com.centerpark.manager.service; import com.centerpark.manager.dto.response.*; import com.centerpark.manager.entity.*; import com.centerpark.manager.exception.ResourceNotFoundException; import com.centerpark.manager.repository.*; import lombok.RequiredArgsConstructor; import lombok.extern.slf4j.Slf4j; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal; import java.time.LocalDate; import java.util.UUID;
@Slf4j @Service @RequiredArgsConstructor
public class ContaCorrenteService {
    private static final Long TID = 1L;
    private final ContaCorrenteRepository repo;
    private final BalanceRepository balanceRepo;

    public Page<ContaCorrenteResponse> extrato(Long clienteId, Pageable p) {
        return repo.findByClienteIdOrderByDataMovimentoDesc(clienteId, p).map(this::toResponse);
    }

    public BalanceResponse saldo(Long clienteId) {
        return toBalanceResponse(balanceRepo.findByClienteId(clienteId).orElseThrow(() -> new ResourceNotFoundException("Balance", "clienteId", clienteId)));
    }

    @Transactional
    public ContaCorrenteResponse lancar(Long clienteId, String tipo, BigDecimal valor, String formaPg, String descricao, String docRef) {
        Balance b = balanceRepo.findByClienteId(clienteId).orElse(Balance.builder().tenantId(TID).clienteId(clienteId).saldo(BigDecimal.ZERO).totalReceber(BigDecimal.ZERO).totalPago(BigDecimal.ZERO).build());
        BigDecimal saldoAnt = b.getSaldo();
        BigDecimal saldoNovo = saldoAnt.add(valor);
        b.setSaldo(saldoNovo);
        if ("RECEBER".equals(tipo)) b.setTotalReceber(b.getTotalReceber().add(valor));
        else if ("PAGAR".equals(tipo)) b.setTotalPago(b.getTotalPago().add(valor));
        balanceRepo.save(b);

        ContaCorrente cc = ContaCorrente.builder().tenantId(TID).clienteId(clienteId).tipo(tipo).valor(valor).saldoAnterior(saldoAnt).saldoAtual(saldoNovo).formaPagamento(formaPg).descricao(descricao).documentoReferencia(docRef).dataMovimento(LocalDate.now()).build();
        cc = repo.save(cc);
        log.info("Ledger: cliente={}, tipo={}, valor={}, saldoAnt={}, saldoNovo={}", clienteId, tipo, valor, saldoAnt, saldoNovo);
        return toResponse(cc);
    }

    private ContaCorrenteResponse toResponse(ContaCorrente c) { return ContaCorrenteResponse.builder().id(c.getId()).uuid(c.getUuid()).clienteId(c.getClienteId()).tipo(c.getTipo()).valor(c.getValor()).saldoAnterior(c.getSaldoAnterior()).saldoAtual(c.getSaldoAtual()).formaPagamento(c.getFormaPagamento()).descricao(c.getDescricao()).documentoReferencia(c.getDocumentoReferencia()).dataMovimento(c.getDataMovimento()).createdAt(c.getCreatedAt()).build(); }
    private BalanceResponse toBalanceResponse(Balance b) { return BalanceResponse.builder().uuid(b.getUuid()).clienteId(b.getClienteId()).saldo(b.getSaldo()).totalReceber(b.getTotalReceber()).totalPago(b.getTotalPago()).ultimaAtualizacao(b.getUltimaAtualizacao()).build(); }
}
