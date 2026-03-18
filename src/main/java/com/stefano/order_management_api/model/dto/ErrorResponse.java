package com.stefano.order_management_api.model.dto;

public class ErrorResponse {
    private final String message;
    private final int status;


    public ErrorResponse(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

}
