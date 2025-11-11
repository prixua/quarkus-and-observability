package com.example.service;

import com.example.dto.DataListResponse;
import com.example.model.DataEntity;
import io.quarkus.panache.common.Page;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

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

    public Uni<DataListResponse> listData(int page, int pageSize, String sortField, String sortOrder) {
        Page pageRequest = Page.of(page, pageSize);
        
        io.quarkus.panache.common.Sort sort = sortOrder.equalsIgnoreCase("asc") 
            ? io.quarkus.panache.common.Sort.by(sortField).ascending()
            : io.quarkus.panache.common.Sort.by(sortField).descending();
        
        return DataEntity.<DataEntity>findAll(sort)
            .page(pageRequest)
            .list()
            .flatMap(entities -> 
                DataEntity.count()
                    .map(total -> {
                        var items = entities.stream()
                            .filter(e -> e.id != null) // Filtrar entradas sem ID
                            .map(e -> new DataListResponse.DataItem(
                                e.id.toString(),
                                e.value,
                                e.createdBy,
                                e.createdAt
                            ))
                            .collect(Collectors.toList());
                        
                        return new DataListResponse(items, total, page, pageSize);
                    })
            )
            .onFailure().invoke(throwable -> {
                System.err.println("Error listing data: " + throwable.getMessage());
                throwable.printStackTrace();
            });
    }
}