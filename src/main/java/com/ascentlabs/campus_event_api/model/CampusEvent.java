
package com.ascentlabs.campus_event_api.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CampusEvent {

    private Long id;
    private String title;
    private String description;
    private LocalDate date;
    private String venue;
    private int capacity;
    private List<String> registeredStudents = new ArrayList<>();

    public CampusEvent() {
    }

    public CampusEvent(Long id, String title, String description,
                       LocalDate date, String venue, int capacity) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<String> getRegisteredStudents() {
        return registeredStudents;
    }

    public void setRegisteredStudents(List<String> registeredStudents) {
        this.registeredStudents = registeredStudents;
    }
}
