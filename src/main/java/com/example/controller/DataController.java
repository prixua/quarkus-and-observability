package com.example.controller;

import com.example.dto.DataRequest;
import com.example.dto.DataResponse;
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
}