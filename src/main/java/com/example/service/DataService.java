package com.example.service;

import com.example.model.DataEntity;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;

@ApplicationScoped
public class DataService {

    public Uni<String> saveData(String value, String username) {
        DataEntity entity = new DataEntity(value, username, LocalDateTime.now().toString());
        
        // Gera o ObjectId manualmente antes de persistir
        entity.id = new ObjectId();
        
        // Salva no MongoDB de forma reativa
        return entity.persistOrUpdate()
            .replaceWith(entity)
            .onItem().transform(savedEntity -> {
                String savedId = savedEntity.id.toString();
                System.out.println("Data saved to MongoDB: " + value + " by user: " + username + " with ID: " + savedId);
                return savedId;
            })
            .onFailure().invoke(throwable -> 
                System.err.println("Error during persist: " + throwable.getMessage())
            );
    }
}