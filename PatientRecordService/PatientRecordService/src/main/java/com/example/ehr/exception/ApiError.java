package com.example.ehr.exception;

import lombok.Getter;

import java.time.Instant;

@Getter
public class ApiError {
    private final Instant timestamp = Instant.now();
    private final int status;
    private final String error;
    private final String path;

    public ApiError(int status, String error, String path) {
        this.status = status;
        this.error = error;
        this.path = path;
    }

}