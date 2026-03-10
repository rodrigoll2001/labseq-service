# Labseq REST Service

This project implements a REST service using **Quarkus** that returns values of the Labseq sequence.

## Labseq definition

l(0) = 0  
l(1) = 1  
l(2) = 0  
l(3) = 1

For n > 3:

l(n) = l(n-4) + l(n-3)

Example sequence:

0, 1, 0, 1, 1, 1, 1, 2, 2, 2, 3...

## API Endpoint

GET /labseq/{n}

Example: 

GET http://localhost:8080/labseq/10

Response: 

3

## Running the application

Development mode: 

./mvnw quarkus:dev

Build:

./mvnw package

Run:

java -jar target/quarkus-app/quarkus-run.jar

## Swagger

http://localhost:8080/swagger


## Performance

The algorithm uses **memoization with ConcurrentHashMap caching**, allowing large values such as `l(100000)` to be computed efficiently.

## Tests

Run tests:

./mvnw test

## Simple Web Interface

A simple web UI is available at:

http://localhost:8080

It allows users to input a sequence index and retrieve the Labseq value.