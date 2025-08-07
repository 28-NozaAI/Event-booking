package com.example.eventbooking.resource;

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
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class EventResource {

    @Inject
    private EventService eventService;

    @POST
    @RolesAllowed("admin")
    public Response createEvent(EventDto eventDto, @Context SecurityContext securityContext) {
        Integer userId = JwtUtil.extractUserId(securityContext);
        eventService.createEvent(eventDto, userId);
        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    public Response getAllEvents() {
        return Response.ok(eventService.getAllEvents()).build();
    }

    @POST
    @Path("/{id}/register")
    @RolesAllowed("user")
    public Response registerToEvent(@PathParam("id") Long eventId,
                                    @Context SecurityContext securityContext) {
        Integer userId = JwtUtil.extractUserId(securityContext);
        eventService.registerUserToEvent(userId, eventId);
        return Response.ok().build();
    }
}


