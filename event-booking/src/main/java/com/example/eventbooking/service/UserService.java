package com.example.eventbooking.service;

import com.example.eventbooking.dto.UserLoginDto;
import com.example.eventbooking.dto.UserRegisterDto;
import com.example.eventbooking.entity.User;
import com.example.eventbooking.util.JwtUtil;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

public class UserService {

    @Inject
    private EntityManager em;

    public void register(UserRegisterDto dto) {
        TypedQuery<User> query = em.createQuery("FROM User u WHERE u.username = :username", User.class);
        query.setParameter("username", dto.getUsername());
        if (!query.getResultList().isEmpty()) {
            throw new WebApplicationException("Username already exists", Response.Status.CONFLICT);
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        em.persist(user);
    }

    public String login(UserLoginDto dto) {
        TypedQuery<User> query = em.createQuery("FROM User u WHERE u.username = :username", User.class);
        query.setParameter("username", dto.getUsername());
        User user = query.getResultStream()
                .findFirst()
                .orElseThrow(() -> new WebApplicationException("Invalid credentials", Response.Status.UNAUTHORIZED));

        return JwtUtil.generateToken(user);
    }
}
