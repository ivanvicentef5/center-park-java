package com.centerpark.registrations.repository;

import com.centerpark.registrations.entity.Banco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("BancoRepository Test")
class BancoRepositoryTest {

    @Autowired
    private BancoRepository bancoRepository;

    private Banco banco;

    @BeforeEach
    void setUp() {
        banco = Banco.builder()
                .codigoBanco("001")
                .nome("Banco do Brasil S.A.")
                .nomeReduzido("Banco do Brasil")
                .layoutCnabPadrao("CNAB240")
                .build();
    }

    @Test
    @DisplayName("Deve criar e encontrar banco por UUID")
    void shouldCreateAndFindByUuid() {
        var saved = bancoRepository.save(banco);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getUuid()).isNotNull();

        Optional<Banco> found = bancoRepository.findByUuid(saved.getUuid());
        assertThat(found).isPresent();
        assertThat(found.get().getNome()).isEqualTo("Banco do Brasil S.A.");
    }

    @Test
    @DisplayName("Deve encontrar banco por código")
    void shouldFindByCodigoBanco() {
        bancoRepository.save(banco);

        Optional<Banco> found = bancoRepository.findByCodigoBanco("001");
        assertThat(found).isPresent();
    }

    @Test
    @DisplayName("Deve listar bancos com paginação")
    void shouldListWithPagination() {
        bancoRepository.save(banco);

        var page = bancoRepository.findAll(org.springframework.data.domain.PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    @DisplayName("Deve verificar existência por código")
    void shouldCheckExistenceByCodigo() {
        bancoRepository.save(banco);

        boolean exists = bancoRepository.existsByCodigoBanco("001");
        assertThat(exists).isTrue();
    }
}
