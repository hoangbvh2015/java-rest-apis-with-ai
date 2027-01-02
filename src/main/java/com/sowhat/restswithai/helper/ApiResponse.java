package com.sowhat.restswithai.helper;

import java.util.Map;

import org.springframework.http.HttpStatus;

public class ApiResponse<T> {

    private int status;
    private String message;
    private T data;
    private String error;
    private Map<String, String> details;

    private ApiResponse() {
    }

    public static <T> ApiResponse<T> success(HttpStatus status, String message, T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.status = status.value();
        response.message = message;
        response.data = data;
        return response;
    }

    public static <T> ApiResponse<T> failure(
            HttpStatus status, String message, String error, Map<String, String> details) {
        ApiResponse<T> response = new ApiResponse<>();
        response.status = status.value();
        response.message = message;
        response.error = error;
        response.details = details;
        return response;
    }

    public static <T> ApiResponse<T> failure(HttpStatus status, String message, String error) {
        return failure(status, message, error, null);
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public Map<String, String> getDetails() {
        return details;
    }

    public void setDetails(Map<String, String> details) {
        this.details = details;
    }
}
