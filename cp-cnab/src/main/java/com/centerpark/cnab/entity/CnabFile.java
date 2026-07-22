package com.centerpark.cnab.entity; import com.centerpark.cnab.enums.*; import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="cnab_files",schema="cnab")
public class CnabFile {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,updatable=false) private UUID uuid;
    @Column(nullable=false) private Long tenantId;
    @Column(nullable=false) private Long bankId;
    @Column(nullable=false,length=20) private String tipo;
    @Column(nullable=false,length=20) private String layout;
    @Column(nullable=false) private String filename;
    @Column(name="original_filename") private String originalFilename;
    @Column(name="file_size") private Long fileSize;
    @Column(nullable=false,length=20) @Enumerated(EnumType.STRING) private StatusCNAB status;
    @Column(name="total_registros") private Integer totalRegistros;
    @Column(name="total_erros") private Integer totalErros;
    @Column(columnDefinition="TEXT") private String logProcessamento;
    @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
    private LocalDateTime processedAt;
    @PrePersist protected void onCreate() { if(uuid==null) uuid=UUID.randomUUID(); if(tenantId==null) tenantId=1L; if(status==null) status=StatusCNAB.PENDENTE; createdAt=LocalDateTime.now(); }
}
