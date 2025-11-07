package com.example.controller;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.service.JwtService;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Set;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@PermitAll
public class AuthController {

    @Inject
    JwtService jwtService;

    @ConfigProperty(name = "admin.username")
    String adminUsername;

    @ConfigProperty(name = "admin.password")
    String adminPassword;

    @POST
    @Path("/login")
    public Uni<Response> login(LoginRequest request) {
        return Uni.createFrom().item(() -> {
            if (adminUsername.equals(request.username) && adminPassword.equals(request.password)) {
                String token = jwtService.generateToken(request.username, Set.of("ADMIN"));
                return Response.ok(new LoginResponse(token, "Login successful")).build();
            } else {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity(new LoginResponse(null, "Invalid credentials"))
                        .build();
            }
        });
    }
}