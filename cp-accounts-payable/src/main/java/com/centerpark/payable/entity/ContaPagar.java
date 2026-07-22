package com.centerpark.payable.entity; import com.centerpark.payable.enums.*; import jakarta.persistence.*; import lombok.*; import org.hibernate.annotations.SQLRestriction; import java.math.BigDecimal; import java.time.*; import java.util.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="contas_pagar",schema="payable") @SQLRestriction("deleted_at IS NULL")
public class ContaPagar {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,updatable=false) private UUID uuid;
    @Column(nullable=false) private Long tenantId;
    @Column(nullable=false) private String fornecedor;
    private String descricao;
    private String categoria;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal valorTotal;
    @Column(precision=12,scale=2) private BigDecimal valorPago;
    @Column(nullable=false) private LocalDate dataVencimento;
    private LocalDate dataPagamento;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private StatusConta status;
    @Enumerated(EnumType.STRING) @Column(length=20) private FormaPagamento formaPagamento;
    @Column(columnDefinition="TEXT") private String observacoes;
    @Column(nullable=false) private Boolean isActive;
    @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
    @Column(nullable=false) private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    @PrePersist protected void onCreate() { if(uuid==null) uuid=UUID.randomUUID(); if(tenantId==null) tenantId=1L; if(status==null) status=StatusConta.PENDENTE; if(isActive==null) isActive=true; if(valorPago==null) valorPago=BigDecimal.ZERO; createdAt=LocalDateTime.now(); updatedAt=LocalDateTime.now(); }
    @PreUpdate protected void onUpdate() { updatedAt=LocalDateTime.now(); }
    public void softDelete() { this.deletedAt=LocalDateTime.now(); this.isActive=false; }
    public void baixar(LocalDate d, FormaPagamento f, BigDecimal v) { this.dataPagamento=d; this.formaPagamento=f; this.valorPago=v; this.status=v.compareTo(valorTotal)>=0?StatusConta.PAGO:StatusConta.PARCIAL; }
}
