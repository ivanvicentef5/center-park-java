package com.centerpark.registrations.controller;

import com.centerpark.registrations.dto.common.ApiResponse;
import com.centerpark.registrations.dto.common.PageResponse;
import com.centerpark.registrations.dto.request.BancoRequest;
import com.centerpark.registrations.dto.response.BancoResponse;
import com.centerpark.registrations.service.BancoService;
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
@RequestMapping("/api/banks")
@RequiredArgsConstructor
public class BancoController {

    private final BancoService bancoService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BancoResponse>>> listarBancos(
            @RequestParam(required = false) String nome,
            @PageableDefault(sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {

        var page = bancoService.listarBancos(nome, pageable);
        return ResponseEntity.ok(ApiResponse.success(PageResponse.from(page)));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ApiResponse<BancoResponse>> buscarBanco(@PathVariable UUID uuid) {
        var banco = bancoService.buscarPorUuid(uuid);
        return ResponseEntity.ok(ApiResponse.success(banco));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BancoResponse>> criarBanco(
            @Valid @RequestBody BancoRequest request) {
        var banco = bancoService.criarBanco(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(banco, "Banco cadastrado com sucesso"));
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<ApiResponse<BancoResponse>> atualizarBanco(
            @PathVariable UUID uuid,
            @Valid @RequestBody BancoRequest request) {
        var banco = bancoService.atualizarBanco(uuid, request);
        return ResponseEntity.ok(ApiResponse.success(banco, "Banco atualizado com sucesso"));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<ApiResponse<Void>> removerBanco(@PathVariable UUID uuid) {
        bancoService.removerBanco(uuid);
        return ResponseEntity.ok(ApiResponse.success(null, "Banco removido com sucesso"));
    }
}
