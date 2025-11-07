package com.example.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class DataResponse {
    public String id;
    public String message;

    public DataResponse() {}

    public DataResponse(String id, String message) {
        this.id = id;
        this.message = message;
    }
}