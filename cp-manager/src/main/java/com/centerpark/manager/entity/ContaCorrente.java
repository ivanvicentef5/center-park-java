package com.centerpark.manager.entity; import jakarta.persistence.*; import lombok.*; import java.math.BigDecimal; import java.time.*; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="conta_corrente",schema="manager")
public class ContaCorrente {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,updatable=false) private UUID uuid;
    @Column(nullable=false) private Long tenantId;
    @Column(nullable=false) private Long clienteId;
    @Column(nullable=false,length=20) private String tipo;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal valor;
    @Column(name="saldo_anterior",nullable=false,precision=12,scale=2) private BigDecimal saldoAnterior;
    @Column(name="saldo_atual",nullable=false,precision=12,scale=2) private BigDecimal saldoAtual;
    @Column(name="forma_pagamento",length=20) private String formaPagamento;
    private String descricao;
    @Column(name="documento_referencia") private String documentoReferencia;
    @Column(name="data_movimento",nullable=false) private LocalDate dataMovimento;
    @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
    @PrePersist protected void onCreate() { if(uuid==null) uuid=UUID.randomUUID(); if(tenantId==null) tenantId=1L; if(dataMovimento==null) dataMovimento=LocalDate.now(); createdAt=LocalDateTime.now(); }
}
