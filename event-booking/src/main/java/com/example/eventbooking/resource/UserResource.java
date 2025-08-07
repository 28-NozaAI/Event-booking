package com.example.eventbooking.resource;

import com.example.eventbooking.service.EventService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    private EventService eventService;

    @GET
    @Path("/{id}/events")
    @RolesAllowed("user")
    public Response getUserEvents(@PathParam("id") Integer userId) {
        return Response.ok(eventService.getEventsByUser(userId)).build();
    }
}
