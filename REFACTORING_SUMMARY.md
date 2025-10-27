# LogiExpress - Complete Refactoring Summary

## Overview
This document describes the complete refactoring of the parking management JavaFX application into a courier/logistics management system following SOLID principles and design patterns.

## Architecture Overview

### Design Patterns Implemented

#### 1. **MVC (Model-View-Controller)**
The application maintains the MVC architecture where:
- **Models**: Entity classes representing business data
- **Views**: JavaFX FXML files for UI
- **Controllers**: Handle user interactions and delegate to services

#### 2. **Repository Pattern**
Provides abstraction over data access:
- `IUserRepository`
- `IShipmentRepository`
- `ICourierRepository`
- `IPaymentRepository`

#### 3. **Strategy Pattern**
#### For Rate Calculation:
- `IRateStrategy` - Base interface
- `DistanceRateStrategy` - Calculates cost based on distance
- `WeightRateStrategy` - Calculates cost based on weight
- `VolumeRateStrategy` - Calculates cost based on volume

#### For Payment Processing:
- `IPaymentStrategy` - Base interface
- `SimulatedCardPayment` - Processes card payments
- `SimulatedWalletPayment` - Processes wallet payments

#### 4. **Decorator Pattern**
For Additional Services:
- `BaseRateDecorator` - Base interface
- `PriorityDecorator` - Adds priority surcharge
- `InsuranceDecorator` - Adds insurance cost

#### 5. **Singleton Pattern**
- `ReportGenerator` - Ensures only one instance for report generation

## Project Structure

```
src/main/java/com/uniquindio/edu/co/application/
├── models/                    # Entity classes
│   ├── Address.java
│   ├── AdditionalService.java
│   ├── Admin.java            # Extends UserNew
│   ├── Courier.java
│   ├── Incident.java
│   ├── Payment.java
│   ├── Rate.java
│   ├── Shipment.java
│   ├── UserNew.java         # Base user class
│   ├── Weight.java
│   ├── Dimensions.java
│   ├── Money.java
│   └── Coordinates.java
├── models/enums/
│   ├── Availability.java
│   ├── ShipmentStatus.java
│   ├── PaymentResult.java
│   └── UserRole.java
├── dtos/                     # Data Transfer Objects
│   ├── ShipmentDTO.java
│   ├── RateDTO.java
│   └── PaymentDTO.java
├── repositories/             # Repository interfaces
│   ├── IUserRepository.java
│   ├── IShipmentRepository.java
│   ├── ICourierRepository.java
│   └── IPaymentRepository.java
├── repositories/impl/        # Repository implementations
│   ├── UserRepository.java
│   ├── ShipmentRepository.java
│   ├── CourierRepository.java
│   └── PaymentRepository.java
├── services/                 # Business logic layer
│   ├── UserService.java
│   ├── AdminService.java
│   ├── ShipmentService.java
│   └── PaymentService.java
├── strategies/               # Strategy implementations
│   ├── IRateStrategy.java
│   ├── DistanceRateStrategy.java
│   ├── WeightRateStrategy.java
│   ├── VolumeRateStrategy.java
│   ├── BaseRateDecorator.java
│   ├── PriorityDecorator.java
│   ├── InsuranceDecorator.java
│   ├── IPaymentStrategy.java
│   ├── SimulatedCardPayment.java
│   └── SimulatedWalletPayment.java
├── utils/                    # Utility classes
│   ├── RateCalculator.java
│   ├── ReportGenerator.java
│   └── DTOMapper.java
└── controllers/              # MVC Controllers
    ├── LoginController.java
    ├── DashboardController.java
    ├── ReservationController.java
    └── ReservationsDetailsController.java
```

## Key Entities

### User and Admin
- **UserNew**: Base user with id, fullName, email, phone, password
- **Admin**: Extends UserNew with admin-specific methods

### Courier
- Manages courier information and availability
- Tracks assigned shipments

### Address
- Contains location information with coordinates
- Supports distance calculations

### Shipment
- Core entity tracking package shipments
- Contains origin, destination, weight, dimensions
- Manages shipment status and assigned courier

### Payment
- Handles payment processing
- Supports multiple payment methods via Strategy pattern

## SOLID Principles Applied

### Single Responsibility Principle (SRP)
- Each class has one reason to change
- Services handle business logic, repositories handle data access
- Strategies encapsulate specific algorithms

### Open/Closed Principle (OCP)
- New rate strategies can be added without modifying `RateCalculator`
- New payment strategies can be added without modifying `PaymentService`

### Liskov Substitution Principle (LSP)
- `Admin` can be used anywhere `UserNew` is expected
- Strategy implementations are interchangeable

### Interface Segregation Principle (ISP)
- Small, focused interfaces for repositories
- Clients only depend on methods they use

### Dependency Inversion Principle (DIP)
- Services depend on repository abstractions (interfaces)
- `PaymentService` depends on `IPaymentStrategy` abstraction

## Usage Example

```java
// Create repositories
IUserRepository userRepo = new UserRepository();
IShipmentRepository shipmentRepo = new ShipmentRepository();

// Create services
UserService userService = new UserService(userRepo);
ShipmentService shipmentService = new ShipmentService(shipmentRepo, courierRepo);

// Create a user
UserNew user = userService.createUser("John Doe", "john@example.com", "123456789", "password");

// Create addresses
Address origin = new Address("Home", "123 Main St", "City", new Coordinates(40.7128, -74.0060));
Address destination = new Address("Office", "456 Work Ave", "City", new Coordinates(40.7580, -73.9855));

// Create a shipment
Shipment shipment = shipmentService.create(
    origin, 
    destination, 
    new Weight(5.0, Weight.Unit.KG),
    new Dimensions(30, 30, 30),
    user
);

// Calculate rate using strategies
RateCalculator calculator = new RateCalculator();
calculator.addStrategy(new DistanceRateStrategy());
calculator.addStrategy(new WeightRateStrategy());
calculator.addStrategy(new VolumeRateStrategy());

// Process payment
PaymentService paymentService = new PaymentService(paymentRepo, new SimulatedCardPayment());
PaymentDTO paymentDTO = new PaymentDTO("123", "100.00", "pending");
paymentService.pay(paymentDTO);
```

## Testing
Tests are located in `src/test/java/` and can be run with:
```bash
mvn test
```

## Migration Notes
- Old parking-related models have been replaced with courier system models
- `User.java` has been replaced with `UserNew.java` for the courier system
- The `Parking` class is no longer used in the new architecture
- Controllers need to be updated to use the new services

## Next Steps
1. Update JavaFX views to match the new courier system functionality
2. Implement persistent storage (database)
3. Add more comprehensive validation
4. Implement the UI for creating shipments, managing couriers, etc.
5. Add authentication and authorization

## Benefits of the New Solution
1. **Maintainability**: Clear separation of concerns makes code easier to understand and modify
2. **Testability**: Dependency injection and interfaces make unit testing straightforward
3. **Extensibility**: Design patterns allow for easy addition of new features
4. **Scalability**: Architecture supports growth and additional requirements
5. **SOLID Compliance**: Follows best practices for object-oriented design

