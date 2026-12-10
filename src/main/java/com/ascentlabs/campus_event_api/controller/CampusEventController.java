
package com.ascentlabs.campus_event_api.controller;

import com.ascentlabs.campus_event_api.dto.CreateEventRequest;
import com.ascentlabs.campus_event_api.dto.RegisterRequest;
import com.ascentlabs.campus_event_api.model.CampusEvent;
import com.ascentlabs.campus_event_api.service.CampusEventService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class CampusEventController {

    private final CampusEventService eventService;

    public CampusEventController(CampusEventService eventService) {
        this.eventService = eventService;
    }

    // 1. Create Event
    @PostMapping
    public ResponseEntity<CampusEvent> createEvent(
            @Valid @RequestBody CreateEventRequest request) {

        CampusEvent event = eventService.createEvent(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    // 2. Get All Events
    @GetMapping
    public ResponseEntity<List<CampusEvent>> getAllEvents() {

        return ResponseEntity.ok(eventService.getAllEvents());
    }

    // 3. Register Student for Event
    @PostMapping("/{eventId}/register")
    public ResponseEntity<CampusEvent> registerStudent(
            @PathVariable Long eventId,
            @Valid @RequestBody RegisterRequest request) {

        CampusEvent event = eventService.registerStudent(
                eventId,
                request.getStudentName()
        );

        return ResponseEntity.ok(event);
    }
}

