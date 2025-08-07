package com.example.eventbooking.controllers;

import com.example.eventbooking.dto.UserLoginDto;
import com.example.eventbooking.dto.UserRegisterDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/user")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthController {

    @POST
    @Path("/register")
    public Response register(UserRegisterDto dto) {
        // register logic
        return Response.ok().build();
    }

    @POST
    @Path("/login")
    public Response login(UserLoginDto dto) {
        // login logic, return JWT token
        return Response.ok().build();
    }
}

