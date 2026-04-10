# Class Model Diagram

## Entities
- **Rider** (id, name, location)
- **Driver** (id, name, currentLocation, available, totalRidesCompleted)
- **Ride** (id, rider, driver, distance, status, requestAt)
- **FareReceipt** (rideId, amount, generatedAt)

## Services
- **RiderService** → manages Rider CRUD
- **DriverService** → manages Driver CRUD & availability
- **RideService** → orchestrates rides with injected strategies

## Strategies
- **RideMatchingStrategy** (interface)
    - NearestDriverStrategy
    - LeastActiveDriverStrategy
- **FareStrategy** (interface)
    - DefaultFareStrategy
    - PeakHourFareStrategy