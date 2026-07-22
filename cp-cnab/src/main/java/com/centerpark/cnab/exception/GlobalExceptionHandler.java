package com.centerpark.cnab.exception; import com.centerpark.cnab.dto.common.ApiResponse; import lombok.extern.slf4j.Slf4j; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@Slf4j @RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class) public ResponseEntity<ApiResponse<Void>> handle(Exception ex) { log.error("Erro", ex); return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.error("Erro interno", "internal_error")); }
}
