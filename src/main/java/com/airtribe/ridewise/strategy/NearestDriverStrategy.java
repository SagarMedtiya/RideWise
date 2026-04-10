package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy{

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers){
        List<Driver> availableDrivers = drivers.stream()
                .filter(Driver::isAvailable)
                .toList();

        if(availableDrivers.isEmpty()){
            throw new NoDriverAvailableException("No drivers available for ride");
        }
        //Simple distance calculation based on location names
        //in real system, this would use lat/long coordinates
        return availableDrivers.stream()
                .min((d1, d2) ->{
                    int dist1 = calculateDistance(rider.getLocation(), d1.getCurrentLocation());
                    int dist2 = calculateDistance(rider.getLocation(), d2.getCurrentLocation());

                    return Integer.compare(dist1, dist2);
                })
                .orElseThrow(() -> new NoDriverAvailableException("No drivers available"));
    }
    public int calculateDistance(String loc1, String loc2){
        //Simplified distance calculation
        return Math.abs(loc1.hashCode() - loc2.hashCode())% 100;
    }
}























