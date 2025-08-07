package com.example.eventbooking.service;

import com.example.eventbooking.dto.EventDto;
import com.example.eventbooking.entity.Event;
import com.example.eventbooking.entity.Registration;
import com.example.eventbooking.entity.RegistrationId;
import com.example.eventbooking.entity.User;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class EventService {

    @Inject
    private EntityManager em;

    public void createEvent(EventDto dto, Integer userId) {
        User organizer = em.find(User.class, userId);
        if (organizer == null) throw new WebApplicationException("User not found", Response.Status.NOT_FOUND);

        Event event = new Event();
        event.setTitle(dto.getName());
        event.setDescription(dto.getDescription());
        event.setDate(LocalDateTime.parse(dto.getDate()));
        event.setOrganizer(organizer);

        em.persist(event);
    }

    public List<EventDto> getAllEvents() {
        return em.createQuery("FROM Event", Event.class)
                .getResultList()
                .stream()
                .map(e -> new EventDto(e.getTitle(), e.getDescription(), e.getDate().toString()))
                .collect(Collectors.toList());
    }

    public void registerUserToEvent(Integer userId, Long eventId) {
        RegistrationId id = new RegistrationId();
        id.setUserId(userId);
        id.setEventId(eventId.intValue());

        if (em.find(Registration.class, id) != null) {
            throw new WebApplicationException("Already registered", Response.Status.CONFLICT);
        }

        Registration reg = new Registration();
        reg.setUserId(userId);
        reg.setEventId(eventId.intValue());
        reg.setRegisteredAt(LocalDateTime.now());

        em.persist(reg);
    }

    public List<EventDto> getEventsByUser(Integer userId) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Event> cq = cb.createQuery(Event.class);
        Root<Registration> regRoot = cq.from(Registration.class);
        Join<Registration, Event> eventJoin = regRoot.join("eventId");
        cq.select(eventJoin).where(cb.equal(regRoot.get("userId"), userId));

        return em.createQuery(cq)
                .getResultList()
                .stream()
                .map(e -> new EventDto(e.getTitle(), e.getDescription(), e.getDate().toString()))
                .collect(Collectors.toList());
    }
}
