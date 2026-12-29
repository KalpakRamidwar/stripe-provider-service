# Stripe Provider Service

A Spring Boot microservice that integrates with the **Stripe API** to create hosted checkout sessions. It acts as the payment provider integration layer between the Payment Validation Service and Stripe.

## Overview

The Stripe Provider Service receives checkout requests from the Payment Validation Service, converts them into Stripe-compatible API requests, communicates with Stripe, and returns the hosted checkout session details.

The service is designed using a layered architecture to separate controller, business logic, request preparation, and external API communication.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Payment Gateway:** Stripe API
- **Build Tool:** Maven
- **HTTP Client:** Spring RestClient
- **API Style:** REST
- **Version Control:** Git and GitHub

## Key Features

- Integration with Stripe Checkout Sessions API.
- Creation of hosted checkout sessions.
- Conversion of application requests into Stripe-compatible form data.
- HTTP communication using Spring RestClient.
- Stripe API response processing.
- Handling of Stripe API errors and communication failures.
- Externalized configuration using environment variables.
- Layered application architecture.

## Architecture

```mermaid
flowchart TD
    A[Payment Validation Service]
    B[Stripe Provider Service]
    C[Checkout Session Controller]
    D[Checkout Session Service]
    E[Checkout Session Helper]
    F[Stripe Client]
    G[HTTP Service Engine]
    H[Stripe API]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
    H --> G
    G --> F
    F --> E
    E --> D
    D --> C
    C --> A
```

## Project Structure

```text
stripe-provider-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hulkhiretech/payments/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── helper/
│   │   │       ├── client/
│   │   │       ├── engine/
│   │   │       ├── pojo/
│   │   │       └── exception/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

*Note: Package names and folders above illustrate the application's logical organization.*

## Getting Started

### Prerequisites

- Java JDK 17 or compatible version configured for the project.
- Git.
- Stripe account with test API credentials.
- IDE such as IntelliJ IDEA or VS Code.

Maven does not need to be installed separately because the project includes the Maven Wrapper.

### 1. Clone the Repository

```bash
git clone https://github.com/KalpakRamidwar/stripe-provider-service.git
```

### 2. Navigate to the Project

```bash
cd stripe-provider-service
```

### 3. Configure Environment Variables

The application uses environment variables to load sensitive configuration.

Configure your Stripe test secret key before starting the application.

**Windows PowerShell:**

```powershell
$env:STRIPE_API_KEY="your_stripe_test_secret_key"
```

Do not commit actual API keys or other credentials to GitHub.

The local Spring configuration file is excluded from version control.

### 4. Build and Test

```powershell
.\mvnw.cmd clean test
```

### 5. Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

```text
http://localhost:8083
```

## Configuration

The main application configuration includes:

| Property | Value |
|---|---|
| Application Name | stripe-provider-service |
| Server Port | 8083 |
| Stripe API URL | https://api.stripe.com/v1/checkout/sessions |
| Stripe API Key | Loaded through environment variables |

The Stripe API key is configured using:

```properties
stripe.api.key=${STRIPE_API_KEY}
```

The local configuration is maintained separately and should not be committed to the repository.

## API Documentation

### Create Checkout Session

**Endpoint**

```http
POST /v1/checkout/sessions
```

**Base URL**

```text
http://localhost:8083
```

**Request Headers**

```http
Content-Type: application/json
```

**Request Body**

```json
{
  "cancelUrl": "http://localhost:3000/cancel",
  "successUrl": "http://localhost:3000/success",
  "lineItems": [
    {
      "quantity": 1,
      "currency": "usd",
      "productName": "Sample Product",
      "unitAmount": 2000
    }
  ]
}
```

`unitAmount` is specified in the currency's smallest unit. For example, 2000 represents USD 20.00.

**Example cURL Request**

```bash
curl -X POST http://localhost:8083/v1/checkout/sessions \
-H "Content-Type: application/json" \
-d '{
  "cancelUrl": "http://localhost:3000/cancel",
  "successUrl": "http://localhost:3000/success",
  "lineItems": [
    {
      "quantity": 1,
      "currency": "usd",
      "productName": "Sample Product",
      "unitAmount": 2000
    }
  ]
}'
```

**Successful Response**

HTTP Status: `201 Created`

```json
{
  "providerReference": "cs_test_example123",
  "hostedPageUrl": "https://checkout.stripe.com/c/pay/example"
}
```

The response values above are illustrative. Actual values are returned by Stripe.

## Checkout Session Creation Flow

1. The Payment Validation Service sends a checkout request.
2. The Checkout Session Controller receives the request.
3. The Checkout Session Service handles the business logic.
4. The Checkout Session Helper prepares Stripe-compatible form data.
5. The Stripe Client adds authentication and delegates the HTTP request.
6. The HTTP Service Engine communicates with the Stripe API.
7. The Helper processes the Stripe response.
8. The Service maps the Stripe session ID and checkout URL into the application response.
9. The Controller returns HTTP 201 with the checkout session details.

## Main Component Responsibilities

| Component | Responsibility |
|---|---|
| CheckoutSessionController | Exposes the checkout session REST endpoint. |
| CheckoutSessionService | Coordinates checkout session creation. |
| CheckoutSessionHelper | Prepares Stripe requests and processes responses. |
| StripeClient | Handles Stripe API authentication and delegates requests. |
| HttpServiceEngine | Performs HTTP communication using Spring RestClient. |
| POJO Classes | Represent request, response, and Stripe data objects. |

## Error Handling

The service handles different types of failures:

- **Stripe API errors:** Processes Stripe error responses and extracts relevant error information.
- **HTTP 503 / 504:** Handles service-unavailable and gateway-timeout responses.
- **Unexpected communication failures:** Converts unexpected HTTP communication errors into application-level exceptions.
- **Invalid Stripe responses:** Checks required checkout session information, such as the session ID and hosted checkout URL.

## Future Improvements

- Add automated integration tests with mocked Stripe responses.
- Improve structured logging and monitoring.
- Add API documentation using Swagger/OpenAPI.
- Strengthen production security and configuration management.
- Improve automated deployment using CI/CD.

## Author

**Kalpak Ramidwar**

- GitHub: [KalpakRamidwar](https://github.com/KalpakRamidwar)
- Project Repository: [Stripe Provider Service](https://github.com/KalpakRamidwar/stripe-provider-service)
