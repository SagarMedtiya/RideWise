package com.airtribe.ridewise.model;

import java.time.LocalDateTime;

public class FareReceipt {
    private final String rideId;
    private final double amount;
    private final LocalDateTime generatedAt;
    private final double baseFare;
    private final double perKmRate;
    private final double multiplier;

    public FareReceipt(String rideId, double amount, double baseFare, double perKmRate, double multiplier) {
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = LocalDateTime.now();
        this.baseFare = baseFare;
        this.perKmRate = perKmRate;
        this.multiplier = multiplier;
    }
    public String getRideId() { return rideId; }
    public double getAmount() { return amount; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }

    @Override
    public String toString() {
        return String.format("FareReceipt{rideId='%s', amount=₹%.2f, generatedAt=%s}",
                rideId, amount, generatedAt);
    }
}
