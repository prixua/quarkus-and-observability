package com.example.controller;

import com.example.dto.DataRequest;
import com.example.dto.DataResponse;
import com.example.dto.DataListResponse;
import com.example.service.DataService;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DataController {

    @Inject
    DataService dataService;

    @Inject
    SecurityContext securityContext;

    @POST
    @Path("/data")
    @RolesAllowed("ADMIN")
    public Uni<Response> saveData(DataRequest request) {
        String username = securityContext.getUserPrincipal() != null ?
                securityContext.getUserPrincipal().getName() : "anonymous";

        return dataService.saveData(request.value, username)
                .map(id -> Response.ok(new DataResponse(id, "Data saved successfully")).build())
                .onFailure()
                .recoverWithItem(throwable -> 
                    Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                            .entity(new DataResponse(null, "Error saving data: " + throwable.getMessage()))
                            .build()
                );
    }

    @GET
    @Path("/data")
    @RolesAllowed("ADMIN")
    public Uni<Response> listData(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("pageSize") @DefaultValue("10") int pageSize,
            @QueryParam("sortField") @DefaultValue("createdAt") String sortField,
            @QueryParam("sortOrder") @DefaultValue("desc") String sortOrder) {
        
        if (pageSize > 100) {
            pageSize = 100; // Limite máximo
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        if (page < 0) {
            page = 0;
        }

        return dataService.listData(page, pageSize, sortField, sortOrder)
                .map(result -> Response.ok(result).build())
                .onFailure()
                .recoverWithItem(throwable -> 
                    Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                            .entity(new DataResponse(null, "Error listing data: " + throwable.getMessage()))
                            .build()
                );
    }
}