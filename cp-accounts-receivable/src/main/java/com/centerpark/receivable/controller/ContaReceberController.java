package com.centerpark.receivable.controller;

import com.centerpark.receivable.dto.common.ApiResponse;
import com.centerpark.receivable.dto.common.PageResponse;
import com.centerpark.receivable.dto.request.BaixaRequest;
import com.centerpark.receivable.dto.request.ContaReceberRequest;
import com.centerpark.receivable.dto.response.ContaReceberResponse;
import com.centerpark.receivable.service.ContaReceberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/contas-receber")
@RequiredArgsConstructor
public class ContaReceberController {

    private final ContaReceberService service;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ContaReceberResponse>>> listar(
            @RequestParam(required = false) Long clienteId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String competencia,
            @PageableDefault(sort = "dataVencimento", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(PageResponse.from(service.listar(clienteId, status, competencia, pageable))));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ApiResponse<ContaReceberResponse>> buscar(@PathVariable UUID uuid) {
        return ResponseEntity.ok(ApiResponse.success(service.buscarPorUuid(uuid)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ContaReceberResponse>> criar(@Valid @RequestBody ContaReceberRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(service.criar(request), "Conta criada com sucesso"));
    }

    @PostMapping("/{uuid}/baixar")
    public ResponseEntity<ApiResponse<ContaReceberResponse>> baixar(@PathVariable UUID uuid, @Valid @RequestBody BaixaRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.baixar(uuid, request), "Conta baixada com sucesso"));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<ApiResponse<Void>> remover(@PathVariable UUID uuid) {
        service.remover(uuid);
        return ResponseEntity.ok(ApiResponse.success(null, "Conta removida com sucesso"));
    }
}
