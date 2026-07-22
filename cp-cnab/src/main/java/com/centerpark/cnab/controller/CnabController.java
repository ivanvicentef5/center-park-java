package com.centerpark.cnab.controller; import com.centerpark.cnab.dto.common.*; import com.centerpark.cnab.dto.response.CnabFileResponse; import com.centerpark.cnab.service.CnabService; import lombok.RequiredArgsConstructor; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.web.multipart.MultipartFile; import java.util.UUID;
@RestController @RequestMapping("/api/cnab") @RequiredArgsConstructor
public class CnabController {
    private final CnabService service;
    @PostMapping("/upload") public ResponseEntity<ApiResponse<CnabFileResponse>> upload(@RequestParam MultipartFile file, @RequestParam Long bankId, @RequestParam String tipo, @RequestParam String layout) { return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(service.upload(file, bankId, tipo, layout), "Upload realizado")); }
    @GetMapping("/files") public ResponseEntity<ApiResponse<PageResponse<CnabFileResponse>>> listar(@PageableDefault(size=20) Pageable p) { return ResponseEntity.ok(ApiResponse.success(PageResponse.from(service.listar(p)))); }
    @GetMapping("/files/{uuid}") public ResponseEntity<ApiResponse<CnabFileResponse>> buscar(@PathVariable UUID uuid) { return ResponseEntity.ok(ApiResponse.success(service.buscar(uuid))); }
}
