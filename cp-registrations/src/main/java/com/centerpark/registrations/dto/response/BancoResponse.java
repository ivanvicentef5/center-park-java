package com.centerpark.registrations.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BancoResponse {

    private Long id;
    private UUID uuid;
    private String codigoBanco;
    private String nome;
    private String nomeReduzido;
    private String cnpj;
    private String website;
    private String layoutCnabPadrao;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
