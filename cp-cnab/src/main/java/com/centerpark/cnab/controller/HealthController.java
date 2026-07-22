package com.centerpark.cnab.controller; import com.centerpark.cnab.dto.common.ApiResponse; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime; import java.util.Map;
@RestController @RequestMapping("/api/health")
public class HealthController {
    @GetMapping public ResponseEntity<ApiResponse<Map<String,Object>>> health() { return ResponseEntity.ok(ApiResponse.success(Map.of("status","UP","service","cp-cnab","timestamp",LocalDateTime.now().toString()))); }
    @GetMapping("/ping") public ResponseEntity<ApiResponse<String>> ping() { return ResponseEntity.ok(ApiResponse.success("pong")); }
}
