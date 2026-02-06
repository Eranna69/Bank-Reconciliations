# Bank Reconciliation System

## How to Run

### Prerequisites
- Java 17+
- Maven
- npm or yarn
- PostgreSQL (running locally)
- React 
- Bootstrap
- axios
- Git
- vs code
- intellj idea

### Local Setup
1. Clone the repository  
   ```bash
   git clone <your-github-repo-url>


### Database Setup (Manual)

Create database manually:

PostgreSQL

CREATE DATABASE reconciliation_db;

### Backend setup
cd backend
mvn clean install



### Frontend setup
Run Application

Backend:

cd backend
mvn spring-boot:run


Runs on: http://localhost: based on your mentioned port number in application properties

Frontend:

cd frontend
npm start


Runs on: http://localhost:3000  It is default port


Login Credentials

Use default admin:

Email: admin@example.com  
Password: admin123


Note: Admin user is created manually / via initial script.


### Update DB credentials in:

backend/src/main/resources/application.properties

spring.datasource.url=jdbc:postgresql://localhost:5432/reconciliation_db
spring.datasource.username=postgres
spring.datasource.password=your_password


### How to Use

1.Login

2.Upload internal_ledger.csv

3.Upload bank_statement.csv and Click Reconcile

4.View results in Dashboard

5.Perform Manual Overrides (if needed)

6.Export final reconciled data


### My Experience with Large-Scale Systems

 No, this is new territory

This project demonstrates my system design approach and handling of reconciliation logic at a smaller scale.


### Architecture Diagram
Current Architecture

Browser (React)
      |
      v
Spring Boot API
      |
      v
 PostgreSQL / MySQL
      |
      v
Reconciliation Engine (Sync)


Notes

.Database must be created manually before starting backend
.Tables are auto-created by Hibernate
.CSV sample files provided in assignment were used for testing