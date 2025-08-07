package com.example.eventbooking.resource;

import com.example.eventbooking.dto.UserLoginDto;
import com.example.eventbooking.dto.UserRegisterDto;
import com.example.eventbooking.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    private UserService userService;

    @POST
    @Path("/register")
    public Response register(UserRegisterDto userDto) {
        userService.register(userDto);
        return Response.status(Response.Status.CREATED).build();
    }

    @POST
    @Path("/login")
    public Response login(UserLoginDto loginDto) {
        String token = userService.login(loginDto);
        return Response.ok(Map.of("token", token)).build();
    }
}

