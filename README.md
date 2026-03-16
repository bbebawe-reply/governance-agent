# Governance Agent

A Spring Boot-based AI governance agent that leverages AWS Bedrock for reasoning and OpenSearch for vector storage to provide intelligent chat-based governance services.

## Features

- **AI-Powered Reasoning**: Utilizes Anthropic Claude 3.7 Sonnet via AWS Bedrock for advanced reasoning capabilities.
- **Vector Storage**: Integrates with OpenSearch for efficient vector-based data storage and retrieval.
- **Web Interface**: Provides a simple web-based chat interface using Thymeleaf templates.
- **REST API**: Exposes chat endpoints for programmatic access.
- **Configurable Prompts**: Supports customizable system prompts for tailored responses.

## Prerequisites

- Java 25 or higher
- Maven 3.6+
- Docker and Docker Compose
- AWS account with Bedrock access (access-key, secret-key)
- Ensure `secrets-dev.yaml` is present in `src/main/resources/` with the necessary AWS credentials and secrets:
  ```yaml
  spring:
    ai:
      bedrock:
        aws:
          access-key: YOUR_ACCESS_KEY
          secret-key: YOUR_SECRET_KEY
  ```

Secrets are managed in `secrets-dev.yaml` (not committed to version control).

## Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd governance-agent
   ```

2. Ensure all prerequisites are installed.

## Configuration

The application is configured via `src/main/resources/application.yaml`. Key configurations include:

- **Server Port**: Default 8080, context path `/agent/governance`
- **AWS Bedrock**: Region `eu-west-2`, model `anthropic.claude-3-7-sonnet-20250219-v1:0`
- **OpenSearch**: Local instance at `http://localhost:9200`, index `governance-agent`

Secrets are managed in `secrets-dev.yaml` (not committed to version control).

Customize the system prompt in `src/main/resources/prompts/system-prompt.md`.

## Running the Application

1. Start the OpenSearch services:
   ```bash
   cd docker-compose
   docker-compose -f opensearch.yaml up
   ```

2. Run the Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```

The application will be available at `http://localhost:8080/agent/governance`.

## API Documentation

### Endpoints

- **GET /**: Returns the main chat interface.
- **POST /chat**: Processes a chat query.
  - Parameters:
    - `userId` (query param): Identifier for the user.
    - `query` (request body): The chat query string.
  - Response: AI-generated response string.


## Development

- Run tests: `./mvnw test`
- Build JAR: `./mvnw clean package`
- Run with different profile: `./mvnw spring-boot:run -Dspring-boot.run.profiles=dev`

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Make your changes.
4. Add tests if applicable.
5. Submit a pull request.

