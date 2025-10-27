# LogiExpress - Courier Management System

## Overview
LogiExpress is a comprehensive courier and logistics management system built with JavaFX. The application has been fully refactored from a parking management system to implement a modern courier system following SOLID principles and design patterns.

## Features

- **User Management**: Register and manage users and administrators
- **Shipment Tracking**: Create, track, and manage shipments
- **Courier Management**: Assign couriers to shipments and track their availability
- **Rate Calculation**: Flexible rate calculation using multiple strategies
- **Payment Processing**: Support for multiple payment methods
- **Address Management**: Store and manage delivery addresses with GPS coordinates
- **Reporting**: Generate reports in CSV and PDF formats

## Architecture

The application follows a layered architecture:

### Layers
1. **Presentation Layer**: JavaFX Controllers and Views
2. **Service Layer**: Business logic services
3. **Repository Layer**: Data access abstractions
4. **Model Layer**: Business entities and DTOs

### Design Patterns Implemented

#### Repository Pattern
- Abstracts data access logic
- Facilitates testing and swapping data sources
- Interfaces: `IUserRepository`, `IShipmentRepository`, `ICourierRepository`, `IPaymentRepository`

#### Strategy Pattern
- **Rate Calculation**: Multiple strategies for computing shipment costs (Distance, Weight, Volume)
- **Payment Processing**: Different payment methods (Card, Wallet)

#### Decorator Pattern
- Additional services that can be applied to shipments
- Priority and Insurance decorators

#### Singleton Pattern
- Report generation service

### SOLID Principles

- **Single Responsibility**: Each class has a single, well-defined purpose
- **Open/Closed**: New functionality can be added without modifying existing code
- **Liskov Substitution**: Derived classes are substitutable for their base classes
- **Interface Segregation**: Small, focused interfaces
- **Dependency Inversion**: High-level modules depend on abstractions

## Project Structure

```
src/main/java/com/uniquindio/edu/co/application/
├── models/              # Business entities
│   ├── Address.java
│   ├── Shipment.java
│   ├── Courier.java
│   ├── Payment.java
│   └── ...
├── dtos/                # Data Transfer Objects
├── repositories/        # Repository interfaces
├── repositories/impl/   # Repository implementations
├── services/            # Business logic
├── strategies/          # Strategy pattern implementations
├── utils/               # Utility classes
└── controllers/         # MVC controllers
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- JavaFX SDK 22

### Build and Run

```bash
# Compile the project
mvn clean compile

# Run the application
mvn exec:java

# Package the application
mvn clean package
```

### Running Tests

```bash
mvn test
```

## Usage Example

```java
// Initialize repositories
IUserRepository userRepo = new UserRepository();
IShipmentRepository shipmentRepo = new ShipmentRepository();
ICourierRepository courierRepo = new CourierRepository();
IPaymentRepository paymentRepo = new PaymentRepository();

// Initialize services
UserService userService = new UserService(userRepo);
ShipmentService shipmentService = new ShipmentService(shipmentRepo, courierRepo);
PaymentService paymentService = new PaymentService(paymentRepo, new SimulatedCardPayment());

// Create a user
UserNew user = userService.createUser("John Doe", "john@example.com", "123456789", "password123");

// Create addresses
Address origin = new Address("Home", "123 Main St", "New York", 
    new Coordinates(40.7128, -74.0060));
Address destination = new Address("Office", "456 Work Ave", "New York", 
    new Coordinates(40.7580, -73.9855));

// Create a shipment
Shipment shipment = shipmentService.create(origin, destination, 
    new Weight(5.0, Weight.Unit.KG),
    new Dimensions(30, 30, 30),
    user);

// Calculate rate
RateCalculator calculator = new RateCalculator();
calculator.addStrategy(new DistanceRateStrategy());
calculator.addStrategy(new WeightRateStrategy());
calculator.addStrategy(new VolumeRateStrategy());

ShipmentDTO shipmentDTO = new ShipmentDTO();
// ... populate shipmentDTO
RateDTO rate = calculator.calculate(shipmentDTO);

// Process payment
PaymentDTO paymentDTO = new PaymentDTO("123", rate.getTotal().toString(), "pending");
PaymentResult result = paymentService.pay(paymentDTO);
```

## Key Classes

### Models
- **UserNew**: Base user entity with authentication and profile management
- **Admin**: Administrator user with additional permissions
- **Courier**: Delivery personnel management
- **Shipment**: Core shipment tracking entity
- **Payment**: Payment processing entity
- **Address**: Location with GPS coordinates

### Services
- **UserService**: User management and authentication
- **ShipmentService**: Shipment lifecycle management
- **PaymentService**: Payment processing
- **AdminService**: Administrative operations

### Repositories
All repositories implement the interface pattern for loose coupling:
- **UserRepository**: In-memory user storage
- **ShipmentRepository**: In-memory shipment storage
- **CourierRepository**: In-memory courier storage
- **PaymentRepository**: In-memory payment storage

## Extending the Application

### Adding a New Rate Strategy

```java
public class TimeSensitiveRateStrategy implements IRateStrategy {
    @Override
    public Money compute(ShipmentDTO shipmentDTO) {
        // Implementation
        return new Money(cost);
    }
}

// Usage
calculator.addStrategy(new TimeSensitiveRateStrategy());
```

### Adding a New Payment Method

```java
public class CryptocurrencyPayment implements IPaymentStrategy {
    @Override
    public PaymentResult pay(PaymentDTO paymentDTO) {
        // Implementation
        return PaymentResult.SUCCESS;
    }
}

// Usage
PaymentService service = new PaymentService(repo, new CryptocurrencyPayment());
```

### Adding a New Repository Implementation

```java
public class DatabaseUserRepository implements IUserRepository {
    // Database implementation
}
```

## Migration Guide

For detailed migration information from the old parking system, see [REFACTORING_SUMMARY.md](REFACTORING_SUMMARY.md)

## Testing

Tests are located in `src/test/java/`:
- Unit tests for models
- Integration tests for services
- Repository tests

Run all tests:
```bash
mvn test
```

## Contributing

1. Follow SOLID principles
2. Maintain test coverage
3. Follow existing code structure
4. Document public APIs

## License

This project is part of an academic assignment at Universidad del Quindío.

## Support

For questions or issues, please refer to the documentation in `REFACTORING_SUMMARY.md`

