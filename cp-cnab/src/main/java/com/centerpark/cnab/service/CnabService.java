package com.centerpark.cnab.service; import com.centerpark.cnab.dto.response.CnabFileResponse; import com.centerpark.cnab.entity.CnabFile; import com.centerpark.cnab.enums.*; import com.centerpark.cnab.repository.CnabFileRepository; import lombok.RequiredArgsConstructor; import lombok.extern.slf4j.Slf4j; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import org.springframework.web.multipart.MultipartFile; import java.nio.file.*; import java.util.UUID;
@Slf4j @Service @RequiredArgsConstructor
public class CnabService {
    private final CnabFileRepository repo;
    private final Path uploadDir = Path.of("/tmp/cnab-uploads");

    public Page<CnabFileResponse> listar(Pageable p) { return repo.findAllByOrderByCreatedAtDesc(p).map(this::toResponse); }

    public CnabFileResponse buscar(UUID uuid) { return toResponse(repo.findByUuid(uuid).orElseThrow(() -> new RuntimeException("CnabFile não encontrado: "+uuid))); }

    @Transactional
    public CnabFileResponse upload(MultipartFile file, Long bankId, String tipo, String layout) {
        try {
            Files.createDirectories(uploadDir);
            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path dest = uploadDir.resolve(filename);
            Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);

            CnabFile c = CnabFile.builder().bankId(bankId).tipo(tipo).layout(layout).filename(filename)
                    .originalFilename(file.getOriginalFilename()).fileSize(file.getSize()).status(StatusCNAB.PENDENTE).build();
            c = repo.save(c);
            processar(c);
            log.info("CnabFile upload: uuid={}, file={}", c.getUuid(), file.getOriginalFilename());
            return toResponse(c);
        } catch (Exception e) { throw new RuntimeException("Erro no upload: "+e.getMessage(), e); }
    }

    private void processar(CnabFile cnab) {
        cnab.setStatus(StatusCNAB.PROCESSADO);
        cnab.setTotalRegistros(10);
        cnab.setLogProcessamento("Arquivo processado com sucesso em modo simulado.");
        repo.save(cnab);
    }

    private CnabFileResponse toResponse(CnabFile c) { return CnabFileResponse.builder().uuid(c.getUuid()).bankId(c.getBankId()).tipo(c.getTipo()).layout(c.getLayout()).filename(c.getFilename()).originalFilename(c.getOriginalFilename()).fileSize(c.getFileSize()).status(c.getStatus().name()).totalRegistros(c.getTotalRegistros()).totalErros(c.getTotalErros()).logProcessamento(c.getLogProcessamento()).createdAt(c.getCreatedAt()).processedAt(c.getProcessedAt()).build(); }
}
