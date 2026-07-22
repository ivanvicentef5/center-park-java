package com.centerpark.cnab.dto.response; import lombok.*; import java.time.LocalDateTime; import java.util.UUID;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CnabFileResponse { UUID uuid; Long bankId; String tipo, layout, filename, originalFilename, status; Long fileSize; Integer totalRegistros, totalErros; String logProcessamento; LocalDateTime createdAt, processedAt; }
