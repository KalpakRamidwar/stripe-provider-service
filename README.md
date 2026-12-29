# Stripe Provider Service

A Spring Boot microservice responsible for integrating with Stripe to create and manage hosted checkout sessions as part of a microservices-based payment processing system.

## Overview

The Stripe Provider Service acts as an integration layer between the Payment Validation Service and the Stripe payment gateway.

It receives checkout session requests, communicates with Stripe APIs, processes provider responses, and returns checkout session details to the calling microservice.

This approach separates payment gateway integration from the core payment validation logic.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Payment Gateway:** Stripe
- **Build Tool:** Maven
- **API:** REST APIs
- **HTTP Communication:** Spring RestClient
- **Version Control:** Git and GitHub

## Key Features

- Stripe payment gateway integration.
- Hosted checkout session creation.
- REST API-based communication.
- Request and response handling.
- Payment provider error handling.
- Externalized configuration using environment variables.
- Maven-based build and dependency management.

## Project Structure

```text
stripe-provider-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prerequisites

- Java Development Kit (JDK)
- Maven (optional, Maven Wrapper is included)
- Stripe account and API credentials for local integration
- IDE such as IntelliJ IDEA or VS Code

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/KalpakRamidwar/stripe-provider-service.git
```

### 2. Navigate to the project directory

```bash
cd stripe-provider-service
```

### 3. Configure environment variables

Configure the required application settings and Stripe credentials using environment variables.

Never commit real Stripe secret keys, API credentials, or other sensitive information to GitHub.

### 4. Build and test

Windows PowerShell:

```powershell
.\mvnw.cmd clean test
```

macOS/Linux:

```bash
./mvnw clean test
```

### 5. Run the application

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

macOS/Linux:

```bash
./mvnw spring-boot:run
```

## Configuration

The application uses Spring Boot configuration files and environment-specific profiles.

Make sure the required configuration and environment variables are available before starting the service.

## Future Improvements

- Add comprehensive integration tests.
- Improve API documentation.
- Add centralized logging and monitoring.
- Improve payment error handling and observability.

## Author

**Kalpak Ramidwar**

- GitHub: [KalpakRamidwar](https://github.com/KalpakRamidwar)
