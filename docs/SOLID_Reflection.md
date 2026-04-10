# SOLID Principles Applied

## s- Single Responsibility
- RiderService: Only manages riders
- DriverService: Only manages drivers
- FareCalculator: Only calculates fares

## o - open/closed
- New ride matching strategies can be added without modifying RideService
- New fare strategies can be added without modifying RideService

## L - Liskov Substitution
- Any RideMatchingStrategy can replace another
- Any FareStrategy can replace another

## I - Interface Segregation
- RideMatchingStrategy has only one method
- FareStrategy has only one method

## D - Dependency Inversion
- RideService depends on interfaces, not concrete classes
- Strategies are injected via constructor