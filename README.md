# Fleet Management System

A RESTful backend application built with Java and Spring Boot for managing fleet operations.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman

## Modules
- Driver Module
- Vehicle Module
- Customer Module
- Trip Module
- Maintenance Module

## Features
- Full CRUD REST APIs (GET, POST, PUT, DELETE)
- Layered Architecture (Controller → Service → Repository)
- DTO pattern for request/response handling
- Bean Validation
- Global Exception Handling
- Entity Relationships using JPA/Hibernate
- Integrated with PostgreSQL database

## Project Structure
src/
├── controller/
├── service/
├── serviceImpl/
├── repository/
├── entity/
├── dto/
└── exception/

## How to Run

### Prerequisites
- Java 17+
- PostgreSQL
- Maven

### Steps
1. Clone the repository
   git clone https://github.com/Lokesh-Jonnareddy/fleet-management-system.git

2. Configure PostgreSQL in application.properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/fms
   spring.datasource.username=your_username
   spring.datasource.password=your_password

3. Run the application
   mvn spring-boot:run

4. Test APIs using Postman
   http://localhost:8080

## API Endpoints

### Driver
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/drivers | Get all drivers |
| GET | /api/drivers/{id} | Get driver by ID |
| POST | /api/drivers | Create new driver |
| PUT | /api/drivers/{id} | Update driver |
| DELETE | /api/drivers/{id} | Delete driver |

### Vehicle
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/vehicles | Get all vehicles |
| POST | /api/vehicles | Create new vehicle |
| PUT | /api/vehicles/{id} | Update vehicle |
| DELETE | /api/vehicles/{id} | Delete vehicle |

### Customer
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/customers | Get all customers |
| POST | /api/customers | Create new customer |
| PUT | /api/customers/{id} | Update customer |
| DELETE | /api/customers/{id} | Delete customer |

### Trip
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/trips | Get all trips |
| POST | /api/trips | Create new trip |
| PUT | /api/trips/{id} | Update trip |
| DELETE | /api/trips/{id} | Delete trip |

### Maintenance
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/maintenance | Get all records |
| POST | /api/maintenance | Create new record |
| PUT | /api/maintenance/{id} | Update record |
| DELETE | /api/maintenance/{id} | Delete record |

## Author
Lokesh Jonnareddy
GitHub: https://github.com/Lokesh-Jonnareddy
