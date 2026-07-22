package com.centerpark.payable.controller; import com.centerpark.payable.dto.common.ApiResponse; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime; import java.util.Map;
@RestController @RequestMapping("/api/health")
public class HealthController {
    @GetMapping public ResponseEntity<ApiResponse<Map<String,Object>>> health() { return ResponseEntity.ok(ApiResponse.success(Map.of("status","UP","service","cp-accounts-payable","timestamp",LocalDateTime.now().toString()))); }
    @GetMapping("/ping") public ResponseEntity<ApiResponse<String>> ping() { return ResponseEntity.ok(ApiResponse.success("pong")); }
}
