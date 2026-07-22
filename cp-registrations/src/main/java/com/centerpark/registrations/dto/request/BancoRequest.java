package com.centerpark.registrations.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BancoRequest {

    @NotBlank(message = "Código do banco é obrigatório")
    private String codigoBanco;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String nomeReduzido;

    private String cnpj;

    private String website;

    private String layoutCnabPadrao;
}
