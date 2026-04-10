package com.airtribe.ridewise.model;

public class Driver {
    private final String id;
    private final String name;
    private String currentLocation;
    private boolean available;
    private int totalRidesCompleted;

    public Driver(String id, String name, String currentLocation) {
        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.available = true;
        this.totalRidesCompleted = 0;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public int getTotalRidesCompleted() { return totalRidesCompleted; }
    public void incrementRidesCompleted() { this.totalRidesCompleted++; }

    @Override
    public String toString() {
        return String.format("Driver{id='%s', name='%s', location='%s', available=%s, rides=%d}",
                id, name, currentLocation, available, totalRidesCompleted);
    }
}
