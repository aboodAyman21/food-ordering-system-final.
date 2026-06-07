Food Ordering System - Docker Run Instructions

Option 1: Run all microservices together
1) Open PowerShell inside the main project folder: food-ordering-system
2) Run:
   docker compose up --build

Services ports:
- Order Service: http://localhost:8080
- Payment Service: http://localhost:8081
- User Service: http://localhost:8082
- Delivery Service: http://localhost:8083
- Notification Service: http://localhost:8084

Test order endpoint:
POST http://localhost:8080/orders
Body:
{
  "userId": "U123",
  "productId": "P1",
  "quantity": 2,
  "amount": 50.0
}

Option 2: Build one microservice manually
Example:
cd payment-service
docker build -t payment-service .
docker run -p 8081:8081 payment-service

Important:
The Dockerfiles use a Maven Docker image to build the project, so Maven does not need to be installed on your laptop.
