package com.centerpark.registrations.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResponse {

    private Long id;
    private UUID uuid;
    private Long tenantId;
    private String nome;
    private String cpfCnpj;
    private String email;
    private String telefone;
    private String placaVeiculo;
    private String veiculoDescricao;
    private String endereco;
    private Integer vencimentoDia;
    private String observacoes;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<BancoResponse> bancos;
}
