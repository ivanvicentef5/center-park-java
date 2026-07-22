package com.centerpark.registrations.controller;

import com.centerpark.registrations.dto.request.BancoRequest;
import com.centerpark.registrations.dto.response.BancoResponse;
import com.centerpark.registrations.service.BancoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BancoController.class)
@ActiveProfiles("test")
@DisplayName("BancoController Test")
class BancoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BancoService bancoService;

    private final UUID bancoUuid = UUID.randomUUID();

    @TestConfiguration
    static class TestConfig {
        @Bean
        public ObjectMapper objectMapper() {
            return new ObjectMapper();
        }
    }

    @Test
    @DisplayName("GET /api/banks — deve listar bancos")
    void shouldListBancos() throws Exception {
        var response = BancoResponse.builder()
                .uuid(bancoUuid)
                .codigoBanco("001")
                .nome("Banco do Brasil")
                .build();

        when(bancoService.listarBancos(any(), any()))
                .thenReturn(new PageImpl<>(List.of(response), PageRequest.of(0, 10), 1));

        mockMvc.perform(get("/api/banks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.content[0].nome").value("Banco do Brasil"));
    }

    @Test
    @DisplayName("POST /api/banks — deve criar banco")
    void shouldCreateBanco() throws Exception {
        var request = BancoRequest.builder()
                .codigoBanco("341")
                .nome("Itaú Unibanco S.A.")
                .build();

        var response = BancoResponse.builder()
                .uuid(UUID.randomUUID())
                .codigoBanco("341")
                .nome("Itaú Unibanco S.A.")
                .build();

        when(bancoService.criarBanco(any())).thenReturn(response);

        mockMvc.perform(post("/api/banks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    @DisplayName("POST /api/banks — deve validar campos obrigatórios")
    void shouldValidateRequiredFields() throws Exception {
        var request = BancoRequest.builder().build();

        mockMvc.perform(post("/api/banks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity());
    }
}
