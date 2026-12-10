
package com.ascentlabs.campus_event_api.service;

import com.ascentlabs.campus_event_api.dto.CreateEventRequest;
import com.ascentlabs.campus_event_api.model.CampusEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CampusEventService {

    private final Map<Long, CampusEvent> events = new LinkedHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    // Create a new event
    public CampusEvent createEvent(CreateEventRequest request) {

        Long id = idGenerator.getAndIncrement();

        CampusEvent event = new CampusEvent(
                id,
                request.getTitle().trim(),
                request.getDescription().trim(),
                request.getDate(),
                request.getVenue().trim(),
                request.getCapacity()
        );

        events.put(id, event);

        return event;
    }

    // Get all events
    public List<CampusEvent> getAllEvents() {
        return new ArrayList<>(events.values());
    }

    // Register a student for an event
    public CampusEvent registerStudent(Long eventId, String studentName) {

        CampusEvent event = events.get(eventId);

        if (event == null) {
            throw new java.util.NoSuchElementException(
                    "Event not found with ID: " + eventId
            );
        }

        String name = studentName.trim();

        if (event.getRegisteredStudents().stream()
                .anyMatch(student -> student.equalsIgnoreCase(name))) {
            throw new IllegalStateException(
                    "Student is already registered for this event"
            );
        }

        if (event.getRegisteredStudents().size() >= event.getCapacity()) {
            throw new IllegalStateException(
                    "Event registration is full"
            );
        }

        event.getRegisteredStudents().add(name);

        return event;
    }
}

