package com.centerpark.registrations.service;

import com.centerpark.registrations.dto.request.BancoRequest;
import com.centerpark.registrations.dto.response.BancoResponse;
import com.centerpark.registrations.entity.Banco;
import com.centerpark.registrations.exception.BusinessRuleException;
import com.centerpark.registrations.exception.DuplicateResourceException;
import com.centerpark.registrations.exception.ResourceNotFoundException;
import com.centerpark.registrations.repository.BancoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BancoService {

    private final BancoRepository bancoRepository;

    public Page<BancoResponse> listarBancos(String nome, Pageable pageable) {
        Page<Banco> page;
        if (nome != null && !nome.isBlank()) {
            page = bancoRepository.findByNomeContainingIgnoreCase(nome, pageable);
        } else {
            page = bancoRepository.findAll(pageable);
        }
        return page.map(this::toResponse);
    }

    public BancoResponse buscarPorUuid(UUID uuid) {
        Banco banco = bancoRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Banco", "uuid", uuid));
        return toResponse(banco);
    }

    @Transactional
    public BancoResponse criarBanco(BancoRequest request) {
        if (bancoRepository.existsByCodigoBanco(request.getCodigoBanco())) {
            throw new DuplicateResourceException("Banco", "codigoBanco", request.getCodigoBanco());
        }

        Banco banco = Banco.builder()
                .codigoBanco(request.getCodigoBanco())
                .nome(request.getNome())
                .nomeReduzido(request.getNomeReduzido())
                .cnpj(request.getCnpj())
                .website(request.getWebsite())
                .layoutCnabPadrao(request.getLayoutCnabPadrao())
                .build();

        banco = bancoRepository.save(banco);
        log.info("Banco criado: uuid={}, codigo={}", banco.getUuid(), banco.getCodigoBanco());
        return toResponse(banco);
    }

    @Transactional
    public BancoResponse atualizarBanco(UUID uuid, BancoRequest request) {
        Banco banco = bancoRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Banco", "uuid", uuid));

        // Verificar duplicidade de código
        if (!banco.getCodigoBanco().equals(request.getCodigoBanco()) &&
                bancoRepository.existsByCodigoBanco(request.getCodigoBanco())) {
            throw new DuplicateResourceException("Banco", "codigoBanco", request.getCodigoBanco());
        }

        banco.setCodigoBanco(request.getCodigoBanco());
        banco.setNome(request.getNome());
        banco.setNomeReduzido(request.getNomeReduzido());
        banco.setCnpj(request.getCnpj());
        banco.setWebsite(request.getWebsite());
        banco.setLayoutCnabPadrao(request.getLayoutCnabPadrao());

        banco = bancoRepository.save(banco);
        log.info("Banco atualizado: uuid={}", banco.getUuid());
        return toResponse(banco);
    }

    @Transactional
    public void removerBanco(UUID uuid) {
        Banco banco = bancoRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Banco", "uuid", uuid));

        // Verificar se há clientes vinculados (regra de negócio)
        if (!banco.getClientes().isEmpty()) {
            throw new BusinessRuleException(
                    "Banco não pode ser removido: existem clientes vinculados",
                    "banco_has_clients");
        }

        bancoRepository.delete(banco);
        log.info("Banco removido: uuid={}", uuid);
    }

    private BancoResponse toResponse(Banco banco) {
        return BancoResponse.builder()
                .id(banco.getId())
                .uuid(banco.getUuid())
                .codigoBanco(banco.getCodigoBanco())
                .nome(banco.getNome())
                .nomeReduzido(banco.getNomeReduzido())
                .cnpj(banco.getCnpj())
                .website(banco.getWebsite())
                .layoutCnabPadrao(banco.getLayoutCnabPadrao())
                .isActive(banco.getIsActive())
                .createdAt(banco.getCreatedAt())
                .updatedAt(banco.getUpdatedAt())
                .build();
    }
}
