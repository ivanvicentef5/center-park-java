package com.centerpark.receivable.dto.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private boolean success;
    private T data;
    private String message;
    private String error;

    public static <T> ApiResponse<T> success(T data) { return success(data, "Operação realizada com sucesso"); }
    public static <T> ApiResponse<T> success(T data, String msg) {
        return ApiResponse.<T>builder().success(true).data(data).message(msg).build();
    }
    public static <T> ApiResponse<T> error(String msg, String err) {
        return ApiResponse.<T>builder().success(false).message(msg).error(err).build();
    }
}
