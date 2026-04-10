package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RideService {
    private final List<Ride> rides = new ArrayList<>();
    private final List<FareReceipt> receipts = new ArrayList<>();
    private final RiderService riderService;
    private final DriverService driverService;
    private final RideMatchingStrategy matchingStrategy;
    private final FareStrategy fareStrategy;

    //DIP: depend on abstraction, not concretions
    public RideService(RiderService riderService, DriverService driverService, RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        this.riderService = riderService;
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }
    public Ride requestRide(String riderId, double distance){
        Rider rider = riderService.getRiderById(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found"));
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if(availableDrivers.isEmpty()){
            throw new NoDriverAvailableException("No drivers available for ride");
        }
        //OCP: Matching logic is pluggable via strategy
        Driver assignedDriver = matchingStrategy.findDriver(rider, availableDrivers);
        if(assignedDriver == null){
            throw new NoDriverAvailableException("Could not find a suitable driver");
        }
        String rideId = IdGenerator.generateRideId();
        Ride ride = new Ride(rideId, rider, distance);
        ride.setDriver(assignedDriver);
        ride.setStatus(RideStatus.ASSIGNED);
        //update driver availability(Law of Demeter: only talk to direct collaborators)
        driverService.updateAvailability(assignedDriver.getId(), false);
        rides.add(ride);
        return ride;
    }

    public FareReceipt completeRide(String rideId){
        Ride ride = getRideById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));
        if(ride.getStatus() != RideStatus.ASSIGNED){
            throw new IllegalStateException("Ride must be ASSIGNED to complete");
        }
        ride.setStatus(RideStatus.COMPLETED);

        //OCP: Fare Calculation is pluggable via startegy
        double fare = fareStrategy.calculateFare(ride);
        //Composition: Ride has a FareReceipt
        FareReceipt receipt = new FareReceipt(rideId, fare,0,0,0);

        //Update driver availability and stats
        driverService.updateAvailability(ride.getDriver().getId(), true);
        driverService.incrementDriverRideCount(ride.getDriver().getId());
        return receipt;
    }
    
    public void cancelRide(String rideId){
        Ride ride = getRideById(rideId)
                .orElseThrow(()-> new IllegalArgumentException("Ride not found"));
        if(ride.getStatus() != RideStatus.REQUESTED && ride.getStatus() != RideStatus.ASSIGNED){
            throw new IllegalStateException("Can only cancel REQUESTED or ASSIGNED rides");

        }
        ride.setStatus(RideStatus.CANCELLED);
        //Free up the driver if assigned
        if(ride.getDriver() != null){
            driverService.updateAvailability(ride.getDriver().getId(), true);
        }
        

    }

    public Optional<Ride> getRideById(String id){
        //Law of Demeter: Direct iteration over local collection
        // No deep method chains or external calls
        if(id == null || id.trim().isEmpty()){
            return Optional.empty();
        }
        return rides.stream()
                .filter(ride -> ride.getId().equals(id))
                .findFirst();
    }

    public List<Ride> getAllRides() {
        return new ArrayList<>(rides);
    }
}





































