# Bank API

A simple RESTful banking API built with Java and Spring Boot for study purposes.

## Features

* Create account
* Get all accounts
* Get account by ID
* Deposit money
* Withdraw money

## Technologies

* Java
* Spring Boot
* Maven

## Running the project

```bash
./mvnw spring-boot:run
```

The API will start on:

```txt
http://localhost:8080
```

## Endpoints

### Create account

POST `/accounts`

### Get all accounts

GET `/accounts`

### Get account by ID

GET `/accounts/{id}`

### Deposit

POST `/accounts/{id}/deposit`

### Withdraw

POST `/accounts/{id}/withdraw`
