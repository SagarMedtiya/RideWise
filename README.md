# 🚗 RideWise - Ride-Sharing System

A console-based ride-sharing application demonstrating high-quality Low-Level Design (LLD) with SOLID principles, design patterns, and clean architecture.

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [SOLID Principles Applied](#solid-principles-applied)
- [Design Patterns](#design-patterns)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Usage Guide](#usage-guide)
- [API Reference](#api-reference)
- [Testing](#testing)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)

## 🎯 Overview

RideWise is a simplified ride-sharing system (similar to Uber/Ola) that allows users to:
- Register as riders or drivers
- Request rides with automatic driver matching
- Calculate fares using different pricing strategies
- Track ride lifecycle from request to completion

**Educational Purpose**: This project demonstrates professional software design principles, not production-scale implementation.

## ✨ Features

### Core Features
- ✅ **Rider Management**: Register riders, update locations
- ✅ **Driver Management**: Register drivers, manage availability
- ✅ **Ride Request**: Automatic driver matching based on strategies
- ✅ **Fare Calculation**: Multiple pricing strategies (default, peak hour)
- ✅ **Ride Lifecycle**: REQUESTED → ASSIGNED → COMPLETED/CANCELLED

### Strategic Features
- 🎯 **Pluggable Driver Matching**: 
  - Nearest Driver Strategy
  - Least Active Driver Strategy
- 💰 **Pluggable Fare Calculation**:
  - Default Fare (₹50 + ₹12/km)
  - Peak Hour Fare (1.5x during 8-10 AM & 5-8 PM)

### Design Quality
- 🔧 Easily extendable without modifying existing code
- 🔌 Low coupling between services
- 📖 Maintainable and readable codebase
- 🎨 Clean separation of concerns

## 🛠 Tech Stack

- **Language**: Java 17+
- **Build Tool**: Any (plain Java compilation)
- **Testing**: JUnit 5 (optional)
- **Console**: Interactive CLI

## 🏗 Architecture

### Layered Architecture

┌─────────────────────────────────────┐\
│ Console UI (Main.java) │\
├─────────────────────────────────────┤\
│ Service Layer │\
│ ┌──────────┐ ┌──────────┐ ┌────────┐\
│ │ Rider │ │ Driver │ │ Ride │\
│ │ Service │ │ Service │ │ Service│\
│ └──────────┘ └──────────┘ └────────┘\
├─────────────────────────────────────┤\
│ Strategy Layer │\
│ ┌──────────────┐ ┌──────────────┐ │\
│ │ RideMatching │ │ Fare │ │\
│ │ Strategy │ │ Strategy │ │\
│ └──────────────┘ └──────────────┘ │\
├─────────────────────────────────────┤\
│ Model Layer │\
│ ┌─────┐ ┌──────┐ ┌─────┐ ┌────────┐│\
│ │Rider│ │Driver│ │Ride │ │Receipt ││\
│ └─────┘ └──────┘ └─────┘ └────────┘│\
└─────────────────────────────────────┘┌─────────────────────────────────────┐\
│ Console UI (Main.java) │\
├─────────────────────────────────────┤\
│ Service Layer │\
│ ┌──────────┐ ┌──────────┐ ┌────────┐\
│ │ Rider │ │ Driver │ │ Ride │\
│ │ Service │ │ Service │ │ Service│\
│ └──────────┘ └──────────┘ └────────┘\
├─────────────────────────────────────┤\
│ Strategy Layer │\
│ ┌──────────────┐ ┌──────────────┐ │\
│ │ RideMatching │ │ Fare │ │\
│ │ Strategy │ │ Strategy │ │\
│ └──────────────┘ └──────────────┘ │\
├─────────────────────────────────────┤\
│ Model Layer │\
│ ┌─────┐ ┌──────┐ ┌─────┐ ┌────────┐│\
│ │Rider│ │Driver│ │Ride │ │Receipt ││\
│ └─────┘ └──────┘ └─────┘ └────────┘│\
└─────────────────────────────────────┘

text

### Class Relationships

Rider ──╮\
├──► Ride ◄───► FareReceipt (Composition)\
Driver ─╯

RideService ──┬──► RideMatchingStrategy (Composition)\
└──► FareStrategy (Composition)

text

## 📐 SOLID Principles Applied

### **Single Responsibility
// Each class has one reason to change
RiderService  // Only manages riders
DriverService // Only manages drivers
RideService   // Only orchestrates rides

### Open/Closed

java

// Add new strategies without modifying core logic
public interface FareStrategy { }
public class SurgePricingStrategy implements FareStrategy { }
// No changes needed in RideService!

### Liskov Substitution

java

// Any strategy can replace another
RideMatchingStrategy strategy = new NearestDriverStrategy();
strategy = new LeastActiveDriverStrategy(); // Works perfectly

### Interface Segregation

java

// Small, focused interfaces
public interface RideMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}
// No unnecessary methods

### Dependency Inversion

java

// Depend on abstractions, not concretions
public class RideService {
    private final RideMatchingStrategy matchingStrategy; // Interface
    private final FareStrategy fareStrategy;            // Interface
}

🎨 Design Patterns
------------------

| Pattern | Implementation | Benefit |
| --- | --- | --- |
| Strategy | RideMatchingStrategy, FareStrategy | Pluggable algorithms |
| Composition over Inheritance | Strategies injected into RideService | Flexible runtime behavior |
| Dependency Injection | Constructor injection | Testability, loose coupling |
| Factory | IdGenerator | Centralized ID generation |

📁 Project Structure
--------------------

text

ridewise/
│
├── src/com/airtribe/ridewise/
│   ├── Main.java                          # Console interface
│   │
│   ├── model/                             # Domain entities
│   │   ├── Rider.java
│   │   ├── Driver.java
│   │   ├── Ride.java
│   │   ├── FareReceipt.java
│   │   └── RideStatus.java
│   │
│   ├── service/                           # Business logic
│   │   ├── RiderService.java
│   │   ├── DriverService.java
│   │   └── RideService.java
│   │
│   ├── strategy/                          # Pluggable algorithms
│   │   ├── RideMatchingStrategy.java
│   │   ├── NearestDriverStrategy.java
│   │   ├── LeastActiveDriverStrategy.java
│   │   ├── FareStrategy.java
│   │   ├── DefaultFareStrategy.java
│   │   └── PeakHourFareStrategy.java
│   │
│   ├── exception/                         # Custom exceptions
│   │   └── NoDriverAvailableException.java
│   │
│   └── util/                              # Utilities
│       └── IdGenerator.java
│
├── docs/                                  # Documentation
│   ├── Class_Model.md
│   ├── SOLID_Reflection.md
│   └── Object_Relationships.md
│
├── README.md
└── .gitignore

🚀 Getting Started
------------------

### Prerequisites

-   Java 17 or higher

-   Terminal/Command Prompt

### Installation

1.  Clone the repository

bash

git clone https://github.com/yourusername/ridewise.git
cd ridewise

1.  Compile the code

bash

javac -d out src/com/airtribe/ridewise/**/*.java src/com/airtribe/ridewise/*.java

1.  Run the application

bash

java -cp out com.airtribe.ridewise.Main

### Quick Start with Sample Data

The application preloads sample data:

-   Riders: Alice (Downtown), Bob (Uptown)

-   Drivers: Charlie (Downtown), David (Midtown), Eve (Uptown)

📖 Usage Guide
--------------

### Main Menu Options

text

=== Main Menu ===
1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit

### Step-by-Step Walkthrough

#### 1\. Register a Rider

text

Enter choice: 1
Enter name: John Doe
Enter location: Downtown
✅ Rider registered successfully!
   Rider ID: RID003

#### 2\. Register a Driver

text

Enter choice: 2
Enter name: Jane Smith
Enter location: Downtown
✅ Driver registered successfully!
   Driver ID: DID004

#### 3\. Request a Ride

text

Enter choice: 4
Enter Rider ID: RID003
Enter distance (in km): 15
✅ Ride requested successfully!
   Ride ID: RDE005
   Driver assigned: Jane Smith
   Status: ASSIGNED

#### 4\. Complete Ride

text

Enter choice: 5
Enter Ride ID: RDE005
✅ Ride completed!
   Total Fare: ₹230.00

#### 5\. View All Rides

text

Enter choice: 6
--- All Rides ---
 RDE001 | Rider: Alice | Driver: Charlie | Distance: 10.0km | Status: COMPLETED
 RDE002 | Rider: Bob | Driver: Eve | Distance: 25.0km | Status: COMPLETED
 RDE005 | Rider: John | Driver: Jane | Distance: 15.0km | Status: COMPLETED

### Switching Strategies

To change driver matching or fare calculation, modify the `initializeServices()` method in `Main.java`:

java

// Change matching strategy
RideMatchingStrategy matchingStrategy = new LeastActiveDriverStrategy(); // Instead of NearestDriverStrategy

// Change fare strategy
FareStrategy fareStrategy = new PeakHourFareStrategy(); // Instead of DefaultFareStrategy

📚 API Reference
----------------

### RiderService

| Method | Description |
| --- | --- |
| `registerRider(name, location)` | Create new rider |
| `getRiderById(id)` | Find rider by ID |
| `updateRiderLocation(id, location)` | Update rider's location |

### DriverService

| Method | Description |
| --- | --- |
| `registerDriver(name, location)` | Create new driver |
| `updateAvailability(id, available)` | Set driver on/off duty |
| `getAvailableDrivers()` | List all available drivers |
| `incrementDriverRideCount(id)` | Track completed rides |

### RideService

| Method | Description |
| --- | --- |
| `requestRide(riderId, distance)` | Request new ride (auto-assigns driver) |
| `completeRide(rideId)` | Complete ride and generate receipt |
| `cancelRide(rideId)` | Cancel requested/assigned ride |
| `getRideById(id)` | Find ride by ID |
| `getRidesByRiderId(riderId)` | Get all rides for a rider |

🧪 Testing
----------

### Manual Test Scenarios

1.  Happy Path

    -   Register rider → Request ride → Complete ride → Verify receipt

2.  No Drivers Available

    -   Set all drivers unavailable → Request ride → Should throw exception

3.  Multiple Ride Requests

    -   Request 3 rides with 2 drivers → Verify fair distribution

4.  Cancel Ride

    -   Request ride → Cancel before completion → Driver becomes available

### Sample Test Cases

java

// Test driver matching
Rider rider = riderService.registerRider("Test", "Downtown");
Driver driver1 = driverService.registerDriver("D1", "Downtown");
Driver driver2 = driverService.registerDriver("D2", "Uptown");

Ride ride = rideService.requestRide(rider.getId(), 10);
assertEquals(driver1.getId(), ride.getDriver().getId()); // Nearest driver

🔮 Future Enhancements
----------------------

### Short-term

-   Ride cancellation with fees

-   Driver rating system

-   Real-time location tracking (lat/long)

-   Payment processing

### Long-term

-   Database persistence (PostgreSQL)

-   REST API (Spring Boot)

-   Web interface (React)

-   Mobile app (Flutter)

-   Real-time WebSocket updates

-   Machine learning for demand prediction

🤝 Contributing
---------------

1.  Fork the repository

2.  Create feature branch (`git checkout -b feature/AmazingFeature`)

3.  Commit changes (`git commit -m 'Add AmazingFeature'`)

4.  Push to branch (`git push origin feature/AmazingFeature`)

5.  Open Pull Request

### Coding Standards

-   Follow SOLID principles

-   Maintain test coverage >80%

-   Add JavaDoc for public methods

-   Keep methods small (<20 lines)

📝 License
----------

This project is for educational purposes. Feel free to use and modify for learning.

👥 Authors
----------

-   Your Name - Initial work

🙏 Acknowledgments
------------------

-   SOLID principles by Robert C. Martin

-   Strategy Pattern from Gang of Four

-   Ride-sharing domain inspiration from Uber/Ola

📧 Contact
----------

For questions or feedback, please open an issue on GitHub.

* * * * *

🎯 Key Design Highlights
------------------------

✅ Composition over Inheritance - Strategies injected into services\
✅ Low Coupling - Services communicate via interfaces\
✅ High Cohesion - Each class has single, focused purpose\
✅ Law of Demeter - No deep method chains\
✅ DRY Principle - No duplication in allocation logic\
✅ KISS Principle - Simple entity modeling\
✅ YAGNI Principle - MVP features only

text

### Class Relationships

Rider ──╮\
├──► Ride ◄───► FareReceipt (Composition)\
Driver ─╯

RideService ──┬──► RideMatchingStrategy (Composition)\
└──► FareStrategy (Composition)

text

## 📐 SOLID Principles Applied

### **S**ingle Responsibility
```java
// Each class has one reason to change
RiderService  // Only manages riders
DriverService // Only manages drivers
RideService   // Only orchestrates rides

### Open/Closed

java

// Add new strategies without modifying core logic
public interface FareStrategy { }
public class SurgePricingStrategy implements FareStrategy { }
// No changes needed in RideService!

### Liskov Substitution

java

// Any strategy can replace another
RideMatchingStrategy strategy = new NearestDriverStrategy();
strategy = new LeastActiveDriverStrategy(); // Works perfectly

### Interface Segregation

java

// Small, focused interfaces
public interface RideMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}
// No unnecessary methods

### Dependency Inversion

java

// Depend on abstractions, not concretions
public class RideService {
    private final RideMatchingStrategy matchingStrategy; // Interface
    private final FareStrategy fareStrategy;            // Interface
}

🎨 Design Patterns
------------------

| Pattern | Implementation | Benefit |
| --- | --- | --- |
| Strategy | RideMatchingStrategy, FareStrategy | Pluggable algorithms |
| Composition over Inheritance | Strategies injected into RideService | Flexible runtime behavior |
| Dependency Injection | Constructor injection | Testability, loose coupling |
| Factory | IdGenerator | Centralized ID generation |

📁 Project Structure
--------------------

text

ridewise/
│
├── src/com/airtribe/ridewise/
│   ├── Main.java                          # Console interface
│   │
│   ├── model/                             # Domain entities
│   │   ├── Rider.java
│   │   ├── Driver.java
│   │   ├── Ride.java
│   │   ├── FareReceipt.java
│   │   └── RideStatus.java
│   │
│   ├── service/                           # Business logic
│   │   ├── RiderService.java
│   │   ├── DriverService.java
│   │   └── RideService.java
│   │
│   ├── strategy/                          # Pluggable algorithms
│   │   ├── RideMatchingStrategy.java
│   │   ├── NearestDriverStrategy.java
│   │   ├── LeastActiveDriverStrategy.java
│   │   ├── FareStrategy.java
│   │   ├── DefaultFareStrategy.java
│   │   └── PeakHourFareStrategy.java
│   │
│   ├── exception/                         # Custom exceptions
│   │   └── NoDriverAvailableException.java
│   │
│   └── util/                              # Utilities
│       └── IdGenerator.java
│
├── docs/                                  # Documentation
│   ├── Class_Model.md
│   ├── SOLID_Reflection.md
│   └── Object_Relationships.md
│
├── README.md
└── .gitignore

🚀 Getting Started
------------------

### Prerequisites

-   Java 17 or higher

-   Terminal/Command Prompt

### Installation

1.  Clone the repository

bash

git clone https://github.com/yourusername/ridewise.git
cd ridewise

1.  Compile the code

bash

javac -d out src/com/airtribe/ridewise/**/*.java src/com/airtribe/ridewise/*.java

1.  Run the application

bash

java -cp out com.airtribe.ridewise.Main

### Quick Start with Sample Data

The application preloads sample data:

-   Riders: Alice (Downtown), Bob (Uptown)

-   Drivers: Charlie (Downtown), David (Midtown), Eve (Uptown)

📖 Usage Guide
--------------

### Main Menu Options

text

=== Main Menu ===
1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit

### Step-by-Step Walkthrough

#### 1\. Register a Rider

text

Enter choice: 1
Enter name: John Doe
Enter location: Downtown
✅ Rider registered successfully!
   Rider ID: RID003

#### 2\. Register a Driver

text

Enter choice: 2
Enter name: Jane Smith
Enter location: Downtown
✅ Driver registered successfully!
   Driver ID: DID004

#### 3\. Request a Ride

text

Enter choice: 4
Enter Rider ID: RID003
Enter distance (in km): 15
✅ Ride requested successfully!
   Ride ID: RDE005
   Driver assigned: Jane Smith
   Status: ASSIGNED

#### 4\. Complete Ride

text

Enter choice: 5
Enter Ride ID: RDE005
✅ Ride completed!
   Total Fare: ₹230.00

#### 5\. View All Rides

text

Enter choice: 6
--- All Rides ---
 RDE001 | Rider: Alice | Driver: Charlie | Distance: 10.0km | Status: COMPLETED
 RDE002 | Rider: Bob | Driver: Eve | Distance: 25.0km | Status: COMPLETED
 RDE005 | Rider: John | Driver: Jane | Distance: 15.0km | Status: COMPLETED

### Switching Strategies

To change driver matching or fare calculation, modify the `initializeServices()` method in `Main.java`:

java

// Change matching strategy
RideMatchingStrategy matchingStrategy = new LeastActiveDriverStrategy(); // Instead of NearestDriverStrategy

// Change fare strategy
FareStrategy fareStrategy = new PeakHourFareStrategy(); // Instead of DefaultFareStrategy

📚 API Reference
----------------

### RiderService

| Method | Description |
| --- | --- |
| `registerRider(name, location)` | Create new rider |
| `getRiderById(id)` | Find rider by ID |
| `updateRiderLocation(id, location)` | Update rider's location |

### DriverService

| Method | Description |
| --- | --- |
| `registerDriver(name, location)` | Create new driver |
| `updateAvailability(id, available)` | Set driver on/off duty |
| `getAvailableDrivers()` | List all available drivers |
| `incrementDriverRideCount(id)` | Track completed rides |

### RideService

| Method | Description |
| --- | --- |
| `requestRide(riderId, distance)` | Request new ride (auto-assigns driver) |
| `completeRide(rideId)` | Complete ride and generate receipt |
| `cancelRide(rideId)` | Cancel requested/assigned ride |
| `getRideById(id)` | Find ride by ID |
| `getRidesByRiderId(riderId)` | Get all rides for a rider |

🧪 Testing
----------

### Manual Test Scenarios

1.  Happy Path

    -   Register rider → Request ride → Complete ride → Verify receipt

2.  No Drivers Available

    -   Set all drivers unavailable → Request ride → Should throw exception

3.  Multiple Ride Requests

    -   Request 3 rides with 2 drivers → Verify fair distribution

4.  Cancel Ride

    -   Request ride → Cancel before completion → Driver becomes available

### Sample Test Cases

java

// Test driver matching
Rider rider = riderService.registerRider("Test", "Downtown");
Driver driver1 = driverService.registerDriver("D1", "Downtown");
Driver driver2 = driverService.registerDriver("D2", "Uptown");

Ride ride = rideService.requestRide(rider.getId(), 10);
assertEquals(driver1.getId(), ride.getDriver().getId()); // Nearest driver

🔮 Future Enhancements
----------------------

### Short-term

-   Ride cancellation with fees

-   Driver rating system

-   Real-time location tracking (lat/long)

-   Payment processing

### Long-term

-   Database persistence (PostgreSQL)

-   REST API (Spring Boot)

-   Web interface (React)

-   Mobile app (Flutter)

-   Real-time WebSocket updates

-   Machine learning for demand prediction

🤝 Contributing
---------------

1.  Fork the repository

2.  Create feature branch (`git checkout -b feature/AmazingFeature`)

3.  Commit changes (`git commit -m 'Add AmazingFeature'`)

4.  Push to branch (`git push origin feature/AmazingFeature`)

5.  Open Pull Request

### Coding Standards

-   Follow SOLID principles

-   Maintain test coverage >80%

-   Add JavaDoc for public methods

-   Keep methods small (<20 lines)

📝 License
----------

This project is for educational purposes. Feel free to use and modify for learning.

👥 Authors
----------

-   Your Name - Initial work

🙏 Acknowledgments
------------------

-   SOLID principles by Robert C. Martin

-   Strategy Pattern from Gang of Four

-   Ride-sharing domain inspiration from Uber/Ola

📧 Contact
----------

For questions or feedback, please open an issue on GitHub.

* * * * *

🎯 Key Design Highlights
------------------------

✅ Composition over Inheritance - Strategies injected into services\
✅ Low Coupling - Services communicate via interfaces\
✅ High Cohesion - Each class has single, focused purpose\
✅ Law of Demeter - No deep method chains\
✅ DRY Principle - No duplication in allocation logic\
✅ KISS Principle - Simple entity modeling\
✅ YAGNI Principle - MVP features only
