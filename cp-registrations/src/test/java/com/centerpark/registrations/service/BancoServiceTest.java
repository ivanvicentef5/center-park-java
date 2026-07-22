package com.centerpark.registrations.service;

import com.centerpark.registrations.dto.request.BancoRequest;
import com.centerpark.registrations.dto.response.BancoResponse;
import com.centerpark.registrations.entity.Banco;
import com.centerpark.registrations.exception.BusinessRuleException;
import com.centerpark.registrations.exception.DuplicateResourceException;
import com.centerpark.registrations.exception.ResourceNotFoundException;
import com.centerpark.registrations.repository.BancoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BancoService Test")
class BancoServiceTest {

    @Mock
    private BancoRepository bancoRepository;

    @InjectMocks
    private BancoService bancoService;

    private Banco banco;
    private UUID bancoUuid;

    @BeforeEach
    void setUp() {
        bancoUuid = UUID.randomUUID();
        banco = Banco.builder()
                .id(1L)
                .uuid(bancoUuid)
                .codigoBanco("001")
                .nome("Banco do Brasil S.A.")
                .nomeReduzido("Banco do Brasil")
                .layoutCnabPadrao("CNAB240")
                .isActive(true)
                .build();
    }

    @Test
    @DisplayName("Deve listar bancos com paginação")
    void shouldListBancos() {
        when(bancoRepository.findAll(any(org.springframework.data.domain.Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(banco)));

        Page<BancoResponse> result = bancoService.listarBancos(null, PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getNome()).isEqualTo("Banco do Brasil S.A.");
    }

    @Test
    @DisplayName("Deve buscar banco por UUID")
    void shouldFindByUuid() {
        when(bancoRepository.findByUuid(bancoUuid)).thenReturn(Optional.of(banco));

        BancoResponse result = bancoService.buscarPorUuid(bancoUuid);

        assertThat(result.getCodigoBanco()).isEqualTo("001");
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar UUID inexistente")
    void shouldThrowWhenUuidNotFound() {
        when(bancoRepository.findByUuid(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bancoService.buscarPorUuid(UUID.randomUUID()))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("Deve criar banco com sucesso")
    void shouldCreateBanco() {
        BancoRequest request = BancoRequest.builder()
                .codigoBanco("341")
                .nome("Itaú Unibanco S.A.")
                .layoutCnabPadrao("CNAB400")
                .build();

        when(bancoRepository.existsByCodigoBanco("341")).thenReturn(false);
        when(bancoRepository.save(any())).thenAnswer(i -> {
            Banco b = i.getArgument(0);
            b.setId(2L);
            b.setUuid(UUID.randomUUID());
            return b;
        });

        BancoResponse result = bancoService.criarBanco(request);

        assertThat(result.getCodigoBanco()).isEqualTo("341");
        verify(bancoRepository).save(any());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar banco com código duplicado")
    void shouldThrowWhenDuplicateCodigo() {
        BancoRequest request = BancoRequest.builder()
                .codigoBanco("001")
                .nome("Outro Banco")
                .build();

        when(bancoRepository.existsByCodigoBanco("001")).thenReturn(true);

        assertThatThrownBy(() -> bancoService.criarBanco(request))
                .isInstanceOf(DuplicateResourceException.class);
    }

    @Test
    @DisplayName("Deve remover banco sem clientes vinculados")
    void shouldDeleteBancoWithoutClients() {
        when(bancoRepository.findByUuid(bancoUuid)).thenReturn(Optional.of(banco));

        bancoService.removerBanco(bancoUuid);

        verify(bancoRepository).delete(banco);
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover banco com clientes vinculados")
    void shouldThrowWhenDeletingBancoWithClients() {
        banco.getClientes().add(com.centerpark.registrations.entity.Cliente.builder().id(1L).build());
        when(bancoRepository.findByUuid(bancoUuid)).thenReturn(Optional.of(banco));

        assertThatThrownBy(() -> bancoService.removerBanco(bancoUuid))
                .isInstanceOf(BusinessRuleException.class);
    }
}
