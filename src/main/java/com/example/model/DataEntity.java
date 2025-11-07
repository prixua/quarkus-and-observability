package com.example.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.reactive.ReactivePanacheMongoEntity;

@MongoEntity(collection = "data")
public class DataEntity extends ReactivePanacheMongoEntity {
    
    public String value;
    public String createdBy;
    public String createdAt;

    public DataEntity() {}

    public DataEntity(String value, String createdBy, String createdAt) {
        // Não definir ID aqui - deixar MongoDB gerar
        this.value = value;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }
}