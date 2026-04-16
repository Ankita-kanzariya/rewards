# Retail Rewards Program API

This project provides a Spring Boot REST API that calculates reward points for customers based on their transaction history.

## Business Rules

*   A customer receives 2 points for every dollar spent over $100 in each transaction.
*   A customer receives 1 point for every dollar spent between $50 and $100 in each transaction.
*   Points are calculated per transaction.

For example, a $120 purchase = (2 * $20) + (1 * $50) = 90 points.

## Architecture

The application is structured using a standard layered architecture:

*   **Controller Layer**: Handles incoming HTTP requests and responses.
*   **Service Layer**: Contains the core business logic for calculating points and aggregating summaries.
*   **Model Layer**: Defines the data structures (`Transaction`, `RewardSummary`).
*   **Exception Handling**: A global exception handler maps exceptions to appropriate HTTP status codes.

## Requirements

*   Java 17 or higher
*   Maven

## Running the Application Locally

1.  Clone the repository.
2.  Navigate to the project root directory.
3.  Run the following command using the Maven wrapper:

```bash
./mvnw spring-boot:run
```
(On Windows, use `mvnw.cmd spring-boot:run`)

The application will start on port 8080.

## Testing the API

The API exposes endpoints for retrieving reward summaries following standard REST conventions. The application initializes with mock data for three customers over a three-month period.

**1. Retrieve all reward summaries:**

```bash
curl -X GET http://localhost:8080/api/v1/customers/rewards
```

**2. Retrieve reward summary for a specific customer:**

```bash
curl -X GET http://localhost:8080/api/v1/customers/CUST01/rewards
```
