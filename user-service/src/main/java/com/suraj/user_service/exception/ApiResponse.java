package com.suraj.user_service.exception;

public class ApiResponse<T> {

    private T data;
    private String message;
    private boolean error;

    public ApiResponse(T data, String message, boolean error) {
        this.data = data;
        this.message = message;
        this.error = error;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }
}
