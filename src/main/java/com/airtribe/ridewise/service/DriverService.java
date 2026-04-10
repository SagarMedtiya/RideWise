package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DriverService {
    private final List<Driver> drivers = new ArrayList<>();

    public Driver registerDriver(String name, String location) {
        String id = IdGenerator.generateDriverId();
        Driver driver = new Driver(id, name, location);
        drivers.add(driver);
        return driver;
    }
    public Optional<Driver> getDriverById(String id){
        return drivers.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst();
    }
    public List<Driver> getAllDrivers(){
        return new ArrayList<>(drivers);
    }
    public List<Driver> getAvailableDrivers(){
        return drivers.stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }
    public boolean updateAvailability(String driverId, boolean available){
        return getDriverById(driverId)
                .map(driver ->{
                    driver.setAvailable(available);
                    return true;
                })
                .orElse(false);
    }
    public void incrementDriverRideCount(String driverId){
        getDriverById(driverId).ifPresent(Driver::incrementRidesCompleted);
    }
}






























