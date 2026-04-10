# Object Relationships

## Association
- Rider -> Ride (a rider can have many rides)
- Driver -> Ride (a driver can have many rides)

## Composition
- Ride -> FareReceipt (receipt exits only if ride exists)

## Dependency Injection
- RideService -> RideMatchingStrategy (injected)
- RideService -> FareStrategy (injected)

## Law of Demeter Compliance
- Services only talk to direct collaborators
- No deep method chains like `rider.gerRide().getDriver().getLocation()`