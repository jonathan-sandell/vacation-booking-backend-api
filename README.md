# Vacation Booking Backend API

A Spring Boot backend application developed for a travel booking system. The application provides RESTful services for processing vacation package purchases, managing customer information, and supporting checkout functionality through integration with a front-end application.

## Features

- REST API endpoints for vacation booking operations
- Customer checkout and order processing
- Input validation for booking requests
- Customer, cart, and excursion data management
- Database integration using Spring Data JPA and MySQL
- Layered architecture following Spring Boot best practices

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok

## Architecture

The application follows a layered architecture:

- **Entities** – Domain models representing customers, carts, vacations, excursions, and related data
- **Repositories** – JPA repositories for database access
- **Services** – Business logic for checkout and order processing
- **Controllers** – REST endpoints used by the front-end application

## Project Structure

```text
src/main/java
├── config
├── controllers
├── dao
├── entities
└── services
