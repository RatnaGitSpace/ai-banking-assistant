# AI Banking Customer Support Agent

An AI-powered banking customer support application built using Java, Spring Boot, Spring AI, and Groq LLM.

## Project Overview

The AI Banking Customer Support Agent is designed to provide customers with conversational access to their banking information through a natural language interface.

Instead of navigating multiple banking APIs or manually retrieving account information, customers can interact with the AI assistant using everyday language.

The application uses Spring AI tool calling to connect the language model with backend banking services. The AI interprets customer requests and invokes predefined Java methods to retrieve account balances, transaction history, and transaction summaries.

The backend is responsible for data retrieval, business logic, financial calculations, and account ownership validation.

## Project Objectives

- Build a conversational banking support assistant.
- Integrate a Large Language Model (LLM) with Java backend services.
- Implement AI tool calling using Spring AI.
- Provide secure access to customer-specific banking information.
- Retrieve account balances and transaction history.
- Generate transaction summaries for selected accounts and date ranges.
- Apply authentication and backend authorization to protect customer data.

## Architecture

The application follows a layered Spring Boot architecture integrated with an LLM through Spring AI.

### High-Level Architecture

```text
             Customer
                 |
                 v
          REST Chat API
                 |
                 v
           ChatController
                 |
                 v
          Spring AI ChatClient
                 |
                 v
             Groq LLM
                 |
          Tool Selection
                 |
                 v
            BankingTools
                 |
                 v
           BankingService
                 |
          +------+------+
          |             |
          v             v
    Repositories    Business Logic
          |
          v
       H2 Database
          |
          v
   Banking Information
          |
          v
     AI-generated Response
          |
          v
        Customer
```

### Agentic AI Workflow

The application uses Spring AI tool calling to allow the LLM to interact with predefined backend banking operations.

The workflow is:

1. The customer sends a natural language query through the REST API.
2. The ChatController receives the request and forwards it to Spring AI ChatClient.
3. The ChatClient communicates with the Groq-hosted language model.
4. The LLM interprets the request and determines whether a registered banking tool is required.
5. Spring AI invokes the selected Java method in BankingTools.
6. BankingTools delegates the operation to BankingService.
7. BankingService validates account ownership, applies business rules, and retrieves the required information through repositories.
8. The result is returned to the LLM.
9. The LLM generates a natural language response for the customer.

### Design Principles

- The LLM handles natural language understanding and tool selection.
- Java services handle banking business logic and financial calculations.
- Database access is performed through Spring Data JPA repositories.
- Customer authentication and account ownership validation are enforced by the backend.
- The AI assistant must not invent banking information or perform financial calculations independently.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Core programming language |
| Spring Boot 4.2.0 | Backend application framework |
| Spring AI 2.1.0 | LLM integration and tool calling |
| Groq API | LLM inference provider |
| GPT-OSS-20B | Language model |
| Spring WebMVC | REST API development |
| Spring Data JPA | Database operations and persistence |
| Spring Security | Authentication and authorization |
| H2 Database | In-memory relational database |
| Hibernate | ORM implementation |
| Maven | Dependency management and build automation |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies during unit testing |
| Postman | REST API testing |
| IntelliJ IDEA | Development environment |

## Implemented Features

### 1. Conversational Banking Support
- Accept customer queries through a REST chat endpoint.
- Understand natural language banking requests.
- Use Spring AI tool calling to invoke backend banking operations.
- Generate contextual responses using the LLM.

### 2. Account Management
- Retrieve accounts belonging to the authenticated customer.
- Retrieve the balance of a selected account.
- Validate account ownership before providing information.
- Support multiple accounts with different currencies.

### 3. Transaction Management and History
- Retrieve the latest five transactions for an account.
- Filter transactions by status:
    - SUCCESS
    - FAILED
    - PENDING
- Display transaction amounts with their respective account currencies.
- Preserve transaction timestamps and timezone information.

### 4. Transaction Summary
- Generate an overall transaction summary for a selected account.
- Calculate successful debit and credit amounts separately.
- Calculate failed and pending transaction amounts.
- Display transaction counts by status and transaction type.
- Generate summaries for custom date ranges.
- Generate current-month and previous-month summaries.
- Handle accounts with no matching transactions using zero-valued summaries.

### 5. Security and Validation
- HTTP Basic authentication using Spring Security.
- Customer authentication using database-backed user details.
- BCrypt password encoding.
- Backend account ownership validation.
- Request validation using Jakarta Bean Validation.
- Centralized exception handling.

## API Documentation

### Base URL

```text
http://localhost:8080
```

### Chat API

**Endpoint:** `POST /api/chat`

**Description:** Accepts natural language banking queries and returns AI-generated responses.

**Authentication:** HTTP Basic Authentication

**Request Headers:**

```http
Content-Type: application/json
```

**Request Body:**

```json
{
  "message": "Show me my bank accounts"
}
```

**Example Response:**

```json
{
  "response": "Here are the bank accounts linked to your profile:\n\n| Account Number | Account Type |\n|-----------------|--------------|\n| 1001001001 | SAVINGS |\n| 1001001004 | CURRENT |\n\nLet me know if you’d like details (balance, recent transactions, or a summary) for a specific account!"
}
```

### Sample Queries

Customers can interact with the assistant using natural language.

| Customer Query | Expected Capability |
|---|---|
| Show me my bank accounts | Retrieve customer accounts |
| What is my account balance? | Retrieve account balance |
| Show my recent transactions | Retrieve transaction history |
| Show my failed transactions | Filter failed transactions |
| Give me my transaction summary | Generate overall transaction summary |
| Show my December transactions | Generate current-month summary |
| Show my previous month's summary | Generate previous-month summary |
| Summarize transactions from December 1 to December 10 | Generate date-range summary |

### Example: Transaction Summary Response

**Customer Query:**

```json
{
  "message": "Give me the transaction summary for account 1001001001"
}
```

**API Response:**

```json
{
  "response": "**Transaction Summary for Account 1001001001**\n\n| Category | Amount | Count |\n|----------|--------|-------|\n| **Successful Debit** | ₹ 3,000.00 | 2 |\n| **Successful Credit** | ₹ 10,000.00 | 1 |\n| **Failed** | ₹ 1,500.00 | 1 |\n| **Pending** | ₹ 3,000.00 | 1 |\n| **Total Transactions** | – | 5 |\n\n*Currency: INR*"
}
```

*Note: Financial calculations are performed by the Java backend using BigDecimal. The LLM formats the returned results into a conversational response.*

### Authentication Examples

Sample customer credentials loaded by the application:

| Customer ID | Password |
|---|---|
| CUST001 | password123 |
| CUST002 | password123 |
| CUST003 | password123 |

These are development-only sample credentials. Do not use them in production.

### API Validation

The chat endpoint validates incoming requests.

- Empty messages are rejected.
- Messages exceeding 2,000 characters are rejected.
- Invalid requests return HTTP 400 responses.
- Unauthenticated requests are rejected by Spring Security.

## Project Setup and Execution

### Prerequisites

Install the following:

- Java Development Kit (JDK) 17
- Apache Maven
- IntelliJ IDEA or another Java IDE
- Git
- Postman
- Groq API key

### Clone the Repository

```bash
git clone https://github.com/RatnaGitSpace/ai-banking-assistant.git
```

Navigate to the project directory:

```bash
cd ai-banking-assistant
```

### Configure Groq API Key

Create a Groq API key and configure it as an environment variable.

Windows PowerShell:

```powershell
[Environment]::SetEnvironmentVariable(
    "GROQ_API_KEY",
    "your-groq-api-key",
    "User"
)
```

Restart IntelliJ or the terminal after setting the environment variable.

The application reads the key through:

```properties
spring.ai.openai.api-key=${GROQ_API_KEY}
```

Never commit API keys or credentials to GitHub.

### Build the Application

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

### H2 Database Console

The H2 console is available at:

```text
http://localhost:8080/h2-console
```

Database connection details:

| Property | Value |
|---|---|
| JDBC URL | jdbc:h2:mem:bankingdb |
| Username | sa |
| Password | (empty) |

### Test Using Postman

1. Create a POST request to `http://localhost:8080/api/chat`.
2. Select Authorization → Basic Auth.
3. Enter a sample customer ID and password.
4. Select Body → raw → JSON.
5. Enter a banking query.
6. Send the request and inspect the AI-generated response.

## Testing and Quality Assurance

The application includes unit tests using JUnit 5 and Mockito.

### Current Test Coverage

- Account ownership validation.
- Prevention of unauthorized account access.
- Transaction summary calculation.
- Successful debit and credit amount calculations.
- Failed and pending transaction calculations.
- Date-range validation.
- Null date validation.
- Account ownership verification for valid date ranges.

### Test Execution

Run the following command:

```bash
mvn test
```

### Latest Test Results

| Metric | Result |
|---|---:|
| Tests executed | 7 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

All 7 tests passed successfully.

## Future Enhancements

The following capabilities are planned for future development:

- Implement additional AI banking agents and specialized tools.
- Integrate persistent database storage.
- Introduce JWT-based authentication.
- Add role-based authorization.
- Implement secure fund transfer workflows with explicit customer confirmation.
- Integrate Kafka for event-driven banking operations.
- Add centralized logging and monitoring.
- Introduce Docker-based deployment.
- Explore AWS deployment and cloud infrastructure.
- Improve automated testing and integration test coverage.

## Learning Outcomes

This project provides hands-on experience with:

- Building AI-powered backend applications using Java and Spring Boot.
- Integrating Large Language Models using Spring AI.
- Implementing AI tool calling and agentic workflows.
- Connecting AI capabilities with existing backend services.
- Applying authentication and authorization to banking operations.
- Designing REST APIs and database-backed services.
- Writing unit tests using JUnit and Mockito.