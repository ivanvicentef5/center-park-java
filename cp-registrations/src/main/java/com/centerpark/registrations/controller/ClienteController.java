package com.centerpark.registrations.controller;

import com.centerpark.registrations.dto.common.ApiResponse;
import com.centerpark.registrations.dto.common.PageResponse;
import com.centerpark.registrations.dto.request.ClienteRequest;
import com.centerpark.registrations.dto.response.ClienteResponse;
import com.centerpark.registrations.service.ClienteService;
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
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ClienteResponse>>> listarClientes(
            @RequestParam(required = false) String nome,
            @PageableDefault(sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {

        var page = clienteService.listarClientes(nome, pageable);
        return ResponseEntity.ok(ApiResponse.success(PageResponse.from(page)));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ApiResponse<ClienteResponse>> buscarCliente(@PathVariable UUID uuid) {
        var cliente = clienteService.buscarPorUuid(uuid);
        return ResponseEntity.ok(ApiResponse.success(cliente));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClienteResponse>> criarCliente(
            @Valid @RequestBody ClienteRequest request) {
        var cliente = clienteService.criarCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(cliente, "Cliente cadastrado com sucesso"));
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<ApiResponse<ClienteResponse>> atualizarCliente(
            @PathVariable UUID uuid,
            @Valid @RequestBody ClienteRequest request) {
        var cliente = clienteService.atualizarCliente(uuid, request);
        return ResponseEntity.ok(ApiResponse.success(cliente, "Cliente atualizado com sucesso"));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<ApiResponse<Void>> removerCliente(@PathVariable UUID uuid) {
        clienteService.removerCliente(uuid);
        return ResponseEntity.ok(ApiResponse.success(null, "Cliente removido com sucesso"));
    }
}
