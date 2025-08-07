package com.example.eventbooking.controllers;

import com.example.eventbooking.dto.EventDto;
import com.example.eventbooking.service.EventService;
import com.example.eventbooking.util.JwtUtil;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

@Path("/events")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EventController {

    @Inject
    private EventService eventService;

    @POST
    @RolesAllowed(value = "admin")
    public Response create(EventDto dto, @Context SecurityContext securityContext) {
        Integer userId = JwtUtil.extractUserId(securityContext);
        eventService.createEvent(dto, userId);
        return Response.ok().build();
    }

    @GET
    public Response getAll() {
        return Response.ok(eventService.getAllEvents()).build();
    }

    @POST
    @Path("/{id}/register")
    @RolesAllowed("user")
    public Response registerToEvent(@PathParam("id") int eventId) {
        // register user to event
        return Response.ok().build();
    }
}

