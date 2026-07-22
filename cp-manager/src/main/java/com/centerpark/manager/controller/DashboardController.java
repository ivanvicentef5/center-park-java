package com.centerpark.manager.controller; import com.centerpark.manager.dto.common.*; import com.centerpark.manager.dto.response.*; import com.centerpark.manager.service.DashboardService; import lombok.RequiredArgsConstructor; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/dashboard") @RequiredArgsConstructor
public class DashboardController {
    private final DashboardService service;
    @GetMapping("/resumo") public ResponseEntity<ApiResponse<DashboardResumo>> resumo() { return ResponseEntity.ok(ApiResponse.success(service.resumo())); }
}
