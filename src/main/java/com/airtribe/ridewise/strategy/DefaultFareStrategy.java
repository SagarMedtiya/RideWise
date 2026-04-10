package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy {
    private static final double BASE_FARE = 50.0;
    private static final double PER_KM_RATE = 12.0;

    @Override
    public double calculateFare(Ride ride){
        if(!ride.isCompleted()){
            throw new IllegalStateException("Cannot calculate fare for incomplete ride");
        }
        return BASE_FARE + (ride.getDistance() * PER_KM_RATE);
    }
    @Override
    public String getStrategyName(){
        return "Default Fare (50 + 12/km)";
    }
}
