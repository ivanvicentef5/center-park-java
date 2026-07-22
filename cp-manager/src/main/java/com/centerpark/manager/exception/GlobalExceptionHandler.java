package com.centerpark.manager.exception; import com.centerpark.manager.dto.common.ApiResponse; import lombok.extern.slf4j.Slf4j; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@Slf4j @RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<ApiResponse<Void>> handleNotFound(ResourceNotFoundException ex) { return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage(), "not_found")); }
    @ExceptionHandler(Exception.class) public ResponseEntity<ApiResponse<Void>> handleGeneric(Exception ex) { log.error("Erro interno", ex); return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.error("Erro interno", "internal_error")); }
}
