package com.example.controller;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/health")
@Produces(MediaType.APPLICATION_JSON)
@PermitAll
public class HealthController {

    @GET
    public Uni<Response> health() {
        return Uni.createFrom().item(
            Response.ok()
                .entity("{\"status\":\"UP\",\"service\":\"quarkus-mongodb-jwt\"}")
                .build()
        );
    }
}
