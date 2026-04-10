package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class PeakHourFareStrategy implements FareStrategy {
    private static final double BASE_FARE = 60.0;
    private static final double PER_KM_RATE = 15.0;
    private static final double PEAK_MULTIPLIER = 1.5;

    @Override
    public double calculateFare(Ride ride){
        if (!ride.isCompleted()) {
            throw new IllegalStateException("Cannot calculate fare for incomplete ride");
        }
        double baseFare = BASE_FARE + (ride.getDistance() * PER_KM_RATE);
        if(isPeakHour(ride.getRequestedAt())){
            return baseFare * PEAK_MULTIPLIER;
        }
        return baseFare;
    }
    private boolean isPeakHour(LocalDateTime time){
        LocalTime localTime = time.toLocalTime();
        //peak hours: 8-10am and 5-8pm
        return (localTime.isAfter(LocalTime.of(8, 0)) && localTime.isBefore(LocalTime.of(10, 0))) ||
                (localTime.isAfter(LocalTime.of(17, 0)) && localTime.isBefore(LocalTime.of(20, 0)));
    }
    @Override
    public String getStrategyName(){
        return "Peak Hour Fare (₹60 + ₹15/km, 1.5x during peak)";
    }
}


























