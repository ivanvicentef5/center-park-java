package com.centerpark.manager.controller; import com.centerpark.manager.dto.common.*; import com.centerpark.manager.dto.response.*; import com.centerpark.manager.service.*; import lombok.RequiredArgsConstructor; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.UUID;
@RestController @RequestMapping("/api") @RequiredArgsConstructor
public class ContaCorrenteController {
    private final ContaCorrenteService service;
    @GetMapping("/conta-corrente/clientes/{clienteId}") public ResponseEntity<ApiResponse<PageResponse<ContaCorrenteResponse>>> extrato(@PathVariable Long clienteId, @PageableDefault(size=20) Pageable p) { return ResponseEntity.ok(ApiResponse.success(PageResponse.from(service.extrato(clienteId, p)))); }
    @GetMapping("/conta-corrente/saldo/cliente/{clienteId}") public ResponseEntity<ApiResponse<BalanceResponse>> saldo(@PathVariable Long clienteId) { return ResponseEntity.ok(ApiResponse.success(service.saldo(clienteId))); }
    @PostMapping("/conta-corrente/estornar/{lancamentoId}") public ResponseEntity<ApiResponse<ContaCorrenteResponse>> estornar(@PathVariable UUID lancamentoId) { throw new UnsupportedOperationException("Not implemented"); }
}
