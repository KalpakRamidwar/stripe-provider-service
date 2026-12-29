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

The application runs on port `8083` and integrates with the Stripe Checkout Sessions API.

Configure the following properties in `application.properties`:

```properties
server.port=8083

stripe.api.url=https://api.stripe.com/v1/checkout/sessions

stripe.api.key=${STRIPE_API_KEY}
```

### Environment Variable

Set the Stripe secret API key using the environment variable:

```text
STRIPE_API_KEY=your_stripe_secret_key
```

On Windows PowerShell, you can set it for the current terminal session:

```powershell
$env:STRIPE_API_KEY="your_stripe_secret_key"
```

**Security:** Never commit actual Stripe API keys to GitHub. Use environment variables or a secure secrets manager.

## Future Improvements

- Add comprehensive integration tests.
- Improve API documentation.
- Add centralized logging and monitoring.
- Improve payment error handling and observability.




## API Documentation

### Create Stripe Checkout Session

Creates a hosted checkout session through the Stripe payment gateway.

**Endpoint:** `POST /v1/checkout/sessions`

**Base URL:** `http://localhost:8083`

**Request Headers:**

```http
Content-Type: application/json
```

**Sample Request Body:**

```json
{
  "cancelUrl": "https://example.com/payment/cancel",
  "successUrl": "https://example.com/payment/success",
  "lineItems": [
    {
      "quantity": 2,
      "currency": "USD",
      "productName": "Sample Product",
      "unitAmount": 500
    }
  ]
}
```

**Request Fields:**

| Field | Description |
|---|---|
| `cancelUrl` | URL to redirect the customer if checkout is cancelled |
| `successUrl` | URL to redirect the customer after successful checkout |
| `lineItems` | List of products included in checkout |
| `quantity` | Number of product units |
| `currency` | Three-letter currency code, such as USD |
| `productName` | Name of the product |
| `unitAmount` | Amount per product unit |

**Success Response:**

HTTP Status: `201 Created`

```json
{
  "providerReference": "cs_test_123456",
  "hostedPageUrl": "https://checkout.stripe.com/c/pay/example"
}
```

**Response Fields:**

| Field | Description |
|---|---|
| `providerReference` | Checkout session reference returned by the provider |
| `hostedPageUrl` | Hosted checkout page URL |

*Note: The request and response values above are illustrative examples. Actual values depend on the Stripe integration and application configuration.*



## Checkout Session Creation Flow

The application follows a layered service architecture to create Stripe Checkout Sessions.

1. **Controller Layer:** `CheckoutSessionController` receives the checkout session request through `POST /v1/checkout/sessions`.
2. **Service Layer:** `CheckoutSessionServiceImpl` coordinates the checkout session creation process.
3. **Request Preparation:** `CheckoutSessionHelper.prepareHttpRequest()` prepares the HTTP request using the incoming checkout details.
4. **Stripe Communication:** `StripeClient.makeHttpCall()` sends the HTTP request to Stripe and receives the response.
5. **Response Processing:** `CheckoutSessionHelper.processHttpResponse()` processes the Stripe response and converts it into a `StripeCheckoutSession` object.
6. **Response Mapping:** The service maps Stripe's session ID to `providerReference` and the checkout URL to `hostedPageUrl`.
7. **API Response:** The controller returns the resulting `CheckoutSessionRes` with HTTP status `201 Created`.

### Service Responsibilities

- Coordinate the checkout session creation workflow.
- Delegate HTTP request preparation to the helper class.
- Communicate with Stripe through the client component.
- Process and map Stripe's response.
- Log important execution details.

### Response Mapping

| Stripe Response | Application Response |
|---|---|
| `id` | `providerReference` |
| `url` | `hostedPageUrl` |




## Stripe API Request Preparation and Response Handling

The `CheckoutSessionHelper` class is responsible for preparing Stripe Checkout Session requests and processing Stripe API responses.

### 1. Request Preparation

The application builds an HTTP POST request using the Stripe API URL configured in `application.properties`.

- Uses `application/x-www-form-urlencoded` content type.
- Sets checkout mode to `payment`.
- Adds success and cancellation URLs.
- Converts each line item into Stripe-compatible indexed form parameters.
- Creates an `HttpRequest` object containing the method, URL, headers, and request body.

### 2. Stripe API Communication

The prepared request is passed to `StripeClient`, which communicates with the Stripe API and returns the HTTP response.

### 3. Successful Response Handling

For successful 2xx responses:

- Converts the JSON response into a `StripeCheckoutSession` object.
- Extracts the Stripe Checkout Session ID and hosted checkout URL.
- Checks that both required fields are present.
- Throws an application exception if the response is invalid.

### 4. Error Response Handling

For 4xx and 5xx responses:

- Converts Stripe's error JSON into a `StripeErrorResponse` object.
- Extracts error type, message, parameter, and error code.
- Formats the available error details.
- Throws a `StripeProviderException` with the appropriate HTTP status.

### 5. Error Handling for Unexpected Responses

Unexpected response statuses and invalid successful responses are handled using `INVALID_CHECKOUT_SESSION_RESPONSE` with HTTP 502 Bad Gateway.

### Key Components

| Component | Responsibility |
|---|---|
| `CheckoutSessionHelper` | Prepares requests and processes responses |
| `StripeClient` | Communicates with Stripe |
| `JsonUtil` | Converts JSON into Java objects |
| `StripeCheckoutSession` | Represents Stripe's checkout response |
| `StripeErrorResponse` | Represents Stripe's error response |
| `StripeProviderException` | Handles application-specific errors |




## Stripe Client and Authentication

The `StripeClient` class is responsible for authenticating requests and delegating HTTP communication to `HttpServiceEngine`.

### Responsibilities

1. **API Key Configuration:** Loads the Stripe secret API key from application properties.
2. **Header Configuration:** Ensures that HTTP headers are initialized.
3. **Basic Authentication:** Configures Stripe authentication using HTTP Basic Authentication, with the secret API key as the username and an empty password.
4. **HTTP Execution:** Delegates the prepared request to `HttpServiceEngine`.
5. **Response Handling:** Returns Stripe's HTTP response to the service layer.

### Authentication

The application uses Stripe's Basic Authentication mechanism.

- Username: Stripe secret API key.
- Password: Empty string.

**Security:** Stripe API keys should be stored in environment variables or a secure secrets manager and must never be committed to version control.




## HTTP Service Engine

The `HttpServiceEngine` component is responsible for executing HTTP requests using Spring's `RestClient`.

### Responsibilities

1. **HTTP Request Execution:** Executes requests using the configured HTTP method and URL.
2. **Header Configuration:** Adds request headers, including Stripe authentication and content type.
3. **Request Body:** Passes the form-encoded checkout request body.
4. **Response Handling:** Converts successful responses into `ResponseEntity<String>`.
5. **HTTP Error Handling:** Handles client-side (4xx) and server-side (5xx) HTTP exceptions.
6. **Special Error Handling:** Converts HTTP 503 Service Unavailable and 504 Gateway Timeout into application-specific exceptions.
7. **Unexpected Exceptions:** Converts unexpected communication errors into `HTTP_SERVICE_ERROR` with HTTP 500.

### HTTP Error Handling

| HTTP Status | Application Behaviour |
|---|---|
| 2xx | Returns successful response |
| 4xx | Returns error response for helper processing |
| 5xx (except 503/504) | Returns error response for helper processing |
| 503 | Throws `HTTP_SERVICE_ERROR` |
| 504 | Throws `HTTP_SERVICE_ERROR` |
| Unexpected exception | Throws `HTTP_SERVICE_ERROR` with HTTP 500 |

### Technology

- Spring RestClient
- Spring HTTP
- ResponseEntity
- Custom StripeProviderException |



## Author

**Kalpak Ramidwar**

- GitHub: [KalpakRamidwar](https://github.com/KalpakRamidwar)
