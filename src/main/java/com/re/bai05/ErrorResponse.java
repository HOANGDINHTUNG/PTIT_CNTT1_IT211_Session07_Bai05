package com.re.bai05;

public class ErrorResponse {
    private String errorType;
    private String message;

    public ErrorResponse(String errorType, String message) {
        this.errorType = errorType;
        this.message = message;
    }
    // Getters
    public String getErrorType() { return errorType; }
    public String getMessage() { return message; }
}