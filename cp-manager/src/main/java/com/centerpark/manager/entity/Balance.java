package com.centerpark.manager.entity; import jakarta.persistence.*; import lombok.*; import java.math.BigDecimal; import java.time.*; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="balances",schema="manager")
public class Balance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,updatable=false) private UUID uuid;
    @Column(nullable=false) private Long tenantId;
    @Column(nullable=false) private Long clienteId;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal saldo;
    @Column(name="total_receber",nullable=false,precision=12,scale=2) private BigDecimal totalReceber;
    @Column(name="total_pago",nullable=false,precision=12,scale=2) private BigDecimal totalPago;
    @Column(name="ultima_atualizacao") private LocalDateTime ultimaAtualizacao;
    @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
    @Column(nullable=false) private LocalDateTime updatedAt;
    @PrePersist protected void onCreate() { if(uuid==null) uuid=UUID.randomUUID(); if(tenantId==null) tenantId=1L; if(saldo==null) saldo=BigDecimal.ZERO; if(totalReceber==null) totalReceber=BigDecimal.ZERO; if(totalPago==null) totalPago=BigDecimal.ZERO; var n=LocalDateTime.now(); createdAt=n; updatedAt=n; ultimaAtualizacao=n; }
    @PreUpdate protected void onUpdate() { updatedAt=LocalDateTime.now(); ultimaAtualizacao=LocalDateTime.now(); }
}
