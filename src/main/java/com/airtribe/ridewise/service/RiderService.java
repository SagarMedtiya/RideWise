package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RiderService {
    private final List<Rider> riders = new ArrayList<>();

    public Rider registerRider(String name, String location){
        String id = IdGenerator.generateRiderId();
        Rider rider = new Rider(id, name, location);

        riders.add(rider);
        return rider;
    }
    public Optional<Rider> getRiderById(String id){
        return riders.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }
    public List<Rider> getAllRiders(){
        return new ArrayList<>(riders);
    }
    public boolean updateRiderLocation(String riderId, String newLocation){
        return getRiderById(riderId)
                .map(rider -> {
                    rider.setLocation(newLocation);
                    return true;
                })
                .orElse(false);
    }


}





























