package com.centerpark.receivable.controller;

import com.centerpark.receivable.dto.request.BaixaRequest;
import com.centerpark.receivable.dto.request.ContaReceberRequest;
import com.centerpark.receivable.dto.response.ContaReceberResponse;
import com.centerpark.receivable.service.ContaReceberService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContaReceberController.class)
@ActiveProfiles("test")
@DisplayName("ContaReceberController Test")
class ContaReceberControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @MockBean private ContaReceberService service;

    @Test void shouldList() throws Exception {
        when(service.listar(any(), any(), any(), any()))
                .thenReturn(new PageImpl<>(List.of(ContaReceberResponse.builder().uuid(UUID.randomUUID()).competencia("2026-07").build())));
        mockMvc.perform(get("/api/contas-receber")).andExpect(status().isOk());
    }

    @Test void shouldCreate() throws Exception {
        var req = ContaReceberRequest.builder().clienteId(1L).competencia("2026-07")
                .valorTotal(new BigDecimal("250")).dataVencimento(LocalDate.now()).build();
        when(service.criar(any())).thenReturn(ContaReceberResponse.builder().uuid(UUID.randomUUID()).build());
        mockMvc.perform(post("/api/contas-receber").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))).andExpect(status().isCreated());
    }

    @Test void shouldValidateRequired() throws Exception {
        mockMvc.perform(post("/api/contas-receber").contentType(MediaType.APPLICATION_JSON)
                .content("{}")).andExpect(status().isUnprocessableEntity());
    }

    @Test void shouldBaixar() throws Exception {
        var req = BaixaRequest.builder().dataPagamento(LocalDate.now()).formaPagamento("PIX").valorPago(BigDecimal.TEN).build();
        when(service.baixar(any(), any())).thenReturn(ContaReceberResponse.builder().uuid(UUID.randomUUID()).status("PAGO").build());
        mockMvc.perform(post("/api/contas-receber/{uuid}/baixar", UUID.randomUUID())
                .contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }
}
