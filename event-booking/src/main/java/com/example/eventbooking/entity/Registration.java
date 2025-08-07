package com.example.eventbooking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@IdClass(RegistrationId.class)
public class Registration {
    @Id
    private Integer userId;

    @Id
    private Integer eventId;

    private LocalDateTime registeredAt;
}

