package com.example.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class DataRequest {
    public String value;

    public DataRequest() {}

    public DataRequest(String value) {
        this.value = value;
    }
}