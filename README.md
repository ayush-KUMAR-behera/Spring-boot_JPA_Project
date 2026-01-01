# JPA Hibernate Project (MySQL)

This project demonstrates complete usage of JPA & Hibernate concepts in a
Spring Boot application without REST APIs.  
It focuses on entity mapping, JPQL, lifecycle callbacks, pagination,
custom queries, and database interaction using MySQL.

---

## Tech Stack

- Java 17  
- Spring Boot  
- JPA / Hibernate  
- MySQL  
- Maven  

---

## Concepts Implemented

- Entity Mapping  
  - @OneToOne  
  - @OneToMany  
  - @ManyToOne  
  - @ManyToMany  
- Fetch Types (EAGER, LAZY)  
- Cascade Types  
- JPQL Queries  
- Native SQL Queries  
- Pagination & Sorting  
- Entity Lifecycle Callbacks  
- Custom Repository Methods  

---

## Project Structure

src/main/java  
 ┣ entity  
 ┣ repository  
 ┣ service  
 ┗ main  

---

## Database Configuration

`application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/DEC_12
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=TIGER

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

## Author
Ayush Kumar Behera

