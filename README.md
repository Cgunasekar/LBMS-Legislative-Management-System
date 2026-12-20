LBMS – Legislative Business Management System

Project Overview

LBMS is a microservices-based web application developed to manage legislative business operations. It provides REST APIs, JWT-based authentication, role-based authorization, and a React frontend.

Technologies Used

Java

Spring Boot

Spring Security

Spring Cloud Gateway

JWT Authentication

Spring Data JPA

Hibernate

MySQL

REST APIs

RestTemplate

React.js

Vite

JavaScript

Microservices Architecture

Service

Port

Department Service

8080

Employee Service

8081

CPL Service

8084

Legislative Service

8085

PMBR Service

8086

QA Service

8087

Table Section Service

8088

Approval Workflow Service

8089

Authentication Service

8091

API Gateway

8090

React Frontend

5173

Key Features

Microservices-based architecture.

Centralized API Gateway.

JWT-based user authentication.

Spring Security integration.

BCrypt password encryption.

Role-based authorization with ADMIN and USER roles.

REST API communication using RestTemplate.

Department management with CRUD operations.

React-based login and dashboard.

MySQL database integration.

Frontend

The React frontend provides:

Login page.

Dashboard.

Department management.

JWT token integration with backend APIs.

Configuration

Configure the following environment variables before running the backend services:

DB_USERNAME

DB_PASSWORD

JWT_SECRET

Never commit actual passwords, JWT secrets, or other credentials to GitHub.

Running the Project

Start MySQL.

Configure the required environment variables.

Start the backend microservices.

Start the API Gateway on port 8090.

Start the React frontend.

Frontend commands:

cd lbms-frontend
npm install
npm run dev

Project Purpose

This project demonstrates practical implementation of Java Spring Boot microservices, REST API development, authentication, authorization, service communication, and React frontend integration.