package com.example.carnet.model;

import java.util.UUID;

public class Trip {
    private String id;
    private String destination;
    private String startDate;
    private String endDate;
    private double budget;
    private String notes;

    public Trip() {
        this.id = UUID.randomUUID().toString();
    }

    public Trip(String destination, String startDate, String endDate, double budget, String notes) {
        this();
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.notes = notes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
