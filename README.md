Spring Boot starter for EcoSort backend

This is a minimal scaffold to integrate with the EcoSort React frontend.

Features:
- Maven build (Java 17)
- Spring Web, Spring Data JPA (H2 for dev), Spring Security skeleton with JWT
- Basic entities: User, Bin, SensorEvent
- Controllers: AuthController, BinController, SensorController

Run (dev):
- mvn -f backend/pom.xml spring-boot:run

Set environment variables for production: SPRING_DATASOURCE_URL, JWT_SECRET, etc.
