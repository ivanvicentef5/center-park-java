package com.centerpark.payable.dto.common; import com.fasterxml.jackson.annotation.JsonInclude; import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor @JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> { boolean success; T data; String message, error;
    public static <T> ApiResponse<T> success(T d) { return success(d, "OK"); }
    public static <T> ApiResponse<T> success(T d, String m) { return ApiResponse.<T>builder().success(true).data(d).message(m).build(); }
    public static <T> ApiResponse<T> error(String m, String e) { return ApiResponse.<T>builder().success(false).message(m).error(e).build(); }
}
