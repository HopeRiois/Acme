package com.acme.tienda.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EntityResponse<T> {
    private int status;
    private String message;
    private T data;

    public static <T> EntityResponse<T> ok(T data) {
        return new EntityResponse<>(200, "OK", data);
    }

    public static <T> EntityResponse<T> badRequest(String msg) {
        return new EntityResponse<>(400, msg, null);
    }

    public static <T> EntityResponse<T> error(String msg) {
        return new EntityResponse<>(500, msg, null);
    }
}
