package com.centerpark.registrations.controller;

import com.centerpark.registrations.dto.request.ClienteRequest;
import com.centerpark.registrations.dto.response.ClienteResponse;
import com.centerpark.registrations.exception.ResourceNotFoundException;
import com.centerpark.registrations.service.ClienteService;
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
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClienteController.class)
@ActiveProfiles("test")
@DisplayName("ClienteController Test")
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClienteService clienteService;

    private final UUID clienteUuid = UUID.randomUUID();

    @TestConfiguration
    static class TestConfig {
        @Bean
        public ObjectMapper objectMapper() {
            return new ObjectMapper();
        }
    }

    @Test
    @DisplayName("GET /api/clientes — deve listar clientes")
    void shouldListClientes() throws Exception {
        var response = ClienteResponse.builder()
                .uuid(clienteUuid)
                .nome("João Silva")
                .cpfCnpj("123.456.789-00")
                .vencimentoDia(5)
                .build();

        when(clienteService.listarClientes(any(), any()))
                .thenReturn(new PageImpl<>(List.of(response), PageRequest.of(0, 10), 1));

        mockMvc.perform(get("/api/clientes")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.content[0].nome").value("João Silva"));
    }

    @Test
    @DisplayName("GET /api/clientes/{uuid} — deve buscar cliente por UUID")
    void shouldGetClienteByUuid() throws Exception {
        var response = ClienteResponse.builder()
                .uuid(clienteUuid)
                .nome("João Silva")
                .cpfCnpj("123.456.789-00")
                .build();

        when(clienteService.buscarPorUuid(clienteUuid)).thenReturn(response);

        mockMvc.perform(get("/api/clientes/{uuid}", clienteUuid))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nome").value("João Silva"));
    }

    @Test
    @DisplayName("GET /api/clientes/{uuid} — deve retornar 404 quando não encontrado")
    void shouldReturn404WhenNotFound() throws Exception {
        when(clienteService.buscarPorUuid(any())).thenThrow(new ResourceNotFoundException("Cliente", "uuid", clienteUuid));

        mockMvc.perform(get("/api/clientes/{uuid}", clienteUuid))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/clientes — deve criar cliente")
    void shouldCreateCliente() throws Exception {
        var request = ClienteRequest.builder()
                .nome("Maria Souza")
                .cpfCnpj("987.654.321-00")
                .vencimentoDia(10)
                .build();

        var response = ClienteResponse.builder()
                .uuid(UUID.randomUUID())
                .nome("Maria Souza")
                .cpfCnpj("987.654.321-00")
                .build();

        when(clienteService.criarCliente(any())).thenReturn(response);

        mockMvc.perform(post("/api/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    @DisplayName("POST /api/clientes — deve validar campos obrigatórios")
    void shouldValidateRequiredFields() throws Exception {
        var request = ClienteRequest.builder().build();

        mockMvc.perform(post("/api/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    @DisplayName("DELETE /api/clientes/{uuid} — deve remover cliente")
    void shouldDeleteCliente() throws Exception {
        mockMvc.perform(delete("/api/clientes/{uuid}", clienteUuid))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
