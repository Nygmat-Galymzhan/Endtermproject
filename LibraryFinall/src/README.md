Library Management System (Endterm Project)
Project Overview
This is my backend project for the library management system. The main goal was to create a REST API using Spring Boot and connect it to a PostgreSQL database. I also implemented required Design Patterns and SOLID principles.

Tech Stack
Language: Java (JDK 17 or higher)

Framework: Spring Boot

Database: PostgreSQL

Tools: Maven, IntelliJ IDEA, Postman

Design Patterns Used
I implemented 3 main design patterns as required:

1. Singleton Pattern
   File: LibraryLogger.java

Usage: I created a logging class that has only one instance. It prints messages to the console whenever a user adds or deletes a book.

Why: To ensure we have a single point of access for logging across the app.

2. Factory Pattern
   File: BookFactory.java

Usage: This is used to create Book objects. When I send "EBOOK" in the request, the factory automatically saves it as "ELECTRONIC BOOK" in the database.

Why: To hide the object creation logic from the Controller.

3. Builder Pattern
   File: Inside BookFactory.java

Usage: I used Lombok's @Builder to create book objects nicely without writing a long constructor.

Java
return Book.builder()
.title(title)
.author(author)
.build();

Project Structure (Component Principles)
I followed the Layered Architecture:

controller - Handles HTTP requests.

service - Business logic (calls the repository).

repository - Database connection.

patterns - Contains my Singleton and Factory classes.

All files are grouped inside com.example.libraryfinall to follow the Common Closure Principle (CCP).

API Endpoints
Here are the endpoints I tested using Postman:

1. Add a new Book (POST)
   URL: http://localhost:8080/api/books

Body:

JSON
{
"title": "Harry Potter",
"author": "J.K. Rowling",
"type": "EBOOK",
"price": 3000.0
}
(![Postman POST]([img.png](img.png)))

2. Get All Books (GET)
   URL: http://localhost:8080/api/books

(![Postman GET](![img_1.png](img_1.png))

3. Delete a Book (DELETE)
   URL: http://localhost:8080/api/books/{id}

Database (PostgreSQL)
The project automatically creates a books table. Here is how the data looks in the database:

(![Database](![img_2.png](img_2.png)))