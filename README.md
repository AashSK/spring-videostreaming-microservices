# Spring Microservices Demo

This repository demonstrates a video streaming API example built with Spring Boot and Spring Cloud microservices.

## Overview

The project contains several independent services that work together to provide a simple streaming platform backend:

- api-gateway: routes and manages HTTP requests to the underlying services
- config-server: centralizes service configuration and provides configuration to all services
- movie-catalog-service: contains the business logic for catalog-related operations
- movie-streaming-service: contains the business logic for streaming-related operations
- service-registry: registers all services with Eureka and enables service discovery
- Config: shared configuration properties for the services

## Technologies

- Java 21
- Spring Boot
- Spring Cloud
- Eureka
- Config Server
- MySQL
- Zipkin / distributed tracing
- Gradle

## Prerequisites

Make sure the following Tools are installed:

- Java 21
- MySQL
- Gradle or the provided Gradle wrapper

## Project Structure

```text
spring-microservices/
├── api-gateway/
├── config-server/
├── movie-catalog-service/
├── movie-streaming-service/
├── service-registry/
└── Config/
```

## Getting Started

1. Start the service registry:
   ```bash
   cd spring-microservices/service-registry
   ./gradlew bootRun
   ```

2. Start the config server:
   ```bash
   cd spring-microservices/config-server
   ./gradlew bootRun
   ```

3. Start the business services:
   ```bash
   cd spring-microservices/movie-catalog-service
   ./gradlew bootRun
   ```

   ```bash
   cd spring-microservices/movie-streaming-service
   ./gradlew bootRun
   ```

4. Start the API gateway:
   ```bash
   cd spring-microservices/api-gateway
   ./gradlew bootRun
   ```

5. Start Zipkin with Docker:
   ```bash
   docker run -d -p 9411:9411 openzipkin/zipkin
   ```

## API Usage

Once the services are running, you can use the API.

### Save movie information

Send a POST request (Postman, Bruno, or curl) to:

```bash
curl -X POST http://localhost:8080/api/v1/movies/movie-info/save \
  -H "Content-Type: application/json" \
  -d '[
    {
      "description": "Tutorial for spring boot",
      "id": 1,
      "name": "Spring Security tutorial",
      "path": "SpringSecurity.mp4"
    },
    {
      "description": "Tutorial for Java Tasks",
      "id": 2,
      "name": "Java Background Tasks",
      "path": "JavaFX Background.mp4"
    },
    {
      "description": "Tutorial for JavaFX",
      "id": 3,
      "name": "JavaFX 14",
      "path": "JavaFX14.mp4"
    },
    {
      "description": "Tutorial for Spring and Android",
      "id": 4,
      "name": "Spring Boot Android Client",
      "path": "Spring Boot Android Client.mp4"
    }
  ]'
```

The first video is already available in the videos folder. You can add the other sample videos for testing.

### List all movie information

Send a GET request to:

```bash
curl http://localhost:8090/api/v1/movies/movie-info/list
```

This returns the stored movie information as a JSON array.

### View the frontend

Open the file **app.html** in a browser to view the frontend.

## Architecture Notes

This example shows how Spring Cloud components can be combined in a microservices environment:

- Eureka handles service registration and discovery
- Config Server manages shared configurations for all services
- API Gateway acts as the single entry point for HTTP traffic
- The catalog and streaming services contain the core business logic
- MySQL stores data for the catalog service
- Spring Cloud LoadBalancer handles service-to-service communication between the streaming and catalog service
- Zipkin supports distributed tracing and observability

## License

This project is intended as a demonstration of Spring Cloud microservices architecture.
