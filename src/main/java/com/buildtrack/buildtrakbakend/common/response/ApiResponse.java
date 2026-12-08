package com.buildtrack.buildtrakbakend.common.response;

import lombok.Generated;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    @Generated
    public boolean isSuccess() {
        return this.success;
    }

    @Generated
    public String getMessage() {
        return this.message;
    }

    @Generated
    public T getData() {
        return this.data;
    }

    @Generated
    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
