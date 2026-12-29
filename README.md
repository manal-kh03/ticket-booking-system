# Ticket Booking System – Software Testing Semester Project

## Project Overview

A Java-based Ticket Booking System developed as part of the Software Testing Semester Project.

The project demonstrates software testing principles, Test-Driven Development (TDD), input space partitioning, pairwise testing, dependency injection, and unit testing using JUnit 5 and Mockito.

The system implements a booking workflow that validates booking requests, checks event availability, calculates booking discounts, processes payments, saves successful bookings, and sends confirmation notifications.

## Milestone 2 – Discount Feature

Milestone 2 introduces a customer discount calculation feature.

The `DiscountCalculator` calculates discounts using:

- Base discount: 5%.
- Newsletter subscription bonus: 2%.
- NEW customer bonus: 0%.
- REGULAR customer bonus: 3%.
- PREMIUM customer bonus: 5%.
- Loyalty bonus for 10 or more orders: 5%.
- Maximum discount: 15%.

### Validation Rules

- Customer type cannot be null.
- Order count cannot be negative.
- NEW customers cannot have 10 or more orders.
- The final discount cannot exceed 15%.

### Booking Payment Calculation

The booking manager calculates the subtotal and applies the discount before processing payment.

- Subtotal = Ticket quantity × Price per ticket.
- Discount amount = Subtotal × Discount percentage ÷ 100.
- Final amount = Subtotal − Discount amount.

The payment gateway receives the final discounted amount.

## Technologies

- Java 17
- Apache Maven
- JUnit 5
- Mockito
- JaCoCo
- Git and GitHub

## Requirements

- Java 17 or later
- Maven 3.9 or later
- Git

Verify the installations:

```bash
java -version
mvn -version
git --version
```

## Getting Started

Clone the repository:

```bash
git clone https://github.com/manal-kh03/ticket-booking-system.git
```

Navigate to the project directory:

```bash
cd ticket-booking-system
```

Run all tests:

```bash
mvn clean test
```

## Test Coverage Report

The project uses JaCoCo to measure code coverage.

Generate the report:

```bash
mvn clean test
```

Open the generated report:

```text
target/site/jacoco/index.html
```

### Latest Verified Results

- Tests run: 49
- Failures: 0
- Errors: 0
- Skipped: 0
- Instruction coverage: 100%
- Branch coverage: 100%

## Testing Strategy

The project uses:

- Input Space Partitioning (ISP).
- Pairwise testing for feasible input combinations.
- Focused invalid-input and boundary tests.
- JUnit 5 parameterized tests.
- Mockito mocks for external dependencies.
- Verification of payment gateway interactions.

The test suite covers booking validation, discount calculation, payment processing, booking creation, and booking workflow behavior.

Detailed Milestone 2 test design is documented in:

```text
docs/milestone-2-test-design.md
```

## Main Components

| Component | Responsibility |
|---|---|
| `BookingRequest` | Stores booking information and validates request data. |
| `Booking` | Represents a successfully processed booking. |
| `BookingResult` | Represents the outcome of a booking operation. |
| `BookingManager` | Coordinates booking and discounted payment processing. |
| `DiscountCalculator` | Calculates customer discounts. |
| `CustomerType` | Defines NEW, REGULAR, and PREMIUM customer types. |
| `IPaymentGateway` | Defines the payment processing contract. |
| `IEventRepository` | Defines event availability and booking storage. |
| `INotificationService` | Defines the booking confirmation contract. |

## Development Practices

The project applies:

- Constructor-based Dependency Injection.
- Separation of responsibilities through interfaces.
- Unit testing with JUnit 5.
- Mock-based testing with Mockito.
- Test-Driven Development where supported by the documented Git history.
- Version control using Git and GitHub.

## Project Scope and Limitations

The project does not include:

- Graphical user interface.
- Database implementation.
- REST API.
- Real payment gateway integration.
- Real email or SMS notification integration.
- Production deployment infrastructure.

External services are represented by interfaces and mocked during testing.

## Team Workflow

- Team members contribute using their own GitHub accounts.
- Changes are committed and pushed to the shared repository.
- Tests should be executed before pushing changes.
- The team contribution matrix and final project report document actual contributions.

## AI Usage and Academic Integrity

AI-assisted work must be reviewed, understood, and verified by the team.

Material AI assistance must be disclosed according to the project specification.

Git history must reflect genuine development work and must not be altered to simulate testing stages or contributions.

## Repository

[Ticket Booking System – GitHub](https://github.com/manal-kh03/ticket-booking-system)
