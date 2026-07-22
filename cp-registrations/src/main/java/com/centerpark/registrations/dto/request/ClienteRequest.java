package com.centerpark.registrations.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequest {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "CPF/CNPJ é obrigatório")
    private String cpfCnpj;

    @Email(message = "Email inválido")
    private String email;

    private String telefone;

    private String placaVeiculo;

    private String veiculoDescricao;

    private String endereco;

    @NotNull(message = "Dia de vencimento é obrigatório")
    private Integer vencimentoDia;

    private String observacoes;

    private Set<Long> bancoIds;
}
