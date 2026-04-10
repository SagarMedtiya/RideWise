package com.airtribe.ridewise.model;

import java.time.LocalDateTime;

public class Ride {
    private final String id;
    private final Rider rider;
    private Driver driver;
    private final double distance;
    private RideStatus status;
    private LocalDateTime requestedAt;
    private LocalDateTime completedAt;

    public Ride(String id, Rider rider, double distance) {
        this.id = id;
        this.rider = rider;
        this.distance = distance;
        this.status = RideStatus.REQUESTED;
        this.requestedAt = LocalDateTime.now();
    }

    public String getId(){
        return id;
    }

    public Rider getRider(){ return rider;}
    public Driver getDriver(){ return driver;}
    public void setDriver(Driver driver){
        this.driver = driver;
        this.status = RideStatus.REQUESTED;
    }
    public double getDistance(){ return distance;}
    public RideStatus getStatus(){ return status;}
    public void setStatus(RideStatus status){
        this.status = status;
        if(status == RideStatus.COMPLETED){
            this.completedAt = LocalDateTime.now();
        }
    }
    public LocalDateTime getRequestedAt(){ return requestedAt;}
    public boolean isCompleted(){
        return status == RideStatus.COMPLETED;
    }
    @Override
    public String toString() {
        return String.format("Ride{id='%s', rider='%s', driver='%s', distance=%.2fkm, status=%s}",
                id, rider.getName(),
                driver != null ? driver.getName() : "unassigned",
                distance, status);
    }
}



























