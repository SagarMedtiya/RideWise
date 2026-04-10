package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;

import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        List<Driver> availableDrivers = drivers.stream()
                .filter(Driver::isAvailable)
                .toList();
        if(availableDrivers.isEmpty()){
            throw new NoDriverAvailableException("No drivers available for ride");
        }
        return availableDrivers.stream()
                .min((d1, d2)-> Integer.compare(
                        d1.getTotalRidesCompleted(),
                        d2.getTotalRidesCompleted()
                ))
                .orElseThrow(() -> new NoDriverAvailableException("No drivers available"));
    }
}
