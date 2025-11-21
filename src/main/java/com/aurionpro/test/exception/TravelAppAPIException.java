package com.aurionpro.test.exception;



import org.springframework.http.HttpStatus;

public class TravelAppAPIException extends RuntimeException {

    private final HttpStatus status;
    private final String message;

    public TravelAppAPIException(HttpStatus status, String message) {
        super(message);
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return message;
    }
}