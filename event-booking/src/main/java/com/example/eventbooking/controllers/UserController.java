package com.example.eventbooking.controllers;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserController {

    @GET
    @Path("/{id}/events")
    @RolesAllowed("user")
    public Response getUserEvents(@PathParam("id") int userId) {
        // get events for user
        return Response.ok().build();
    }
}

