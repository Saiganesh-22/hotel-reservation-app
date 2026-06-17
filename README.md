# Hotel Reservation Application

## Overview

Hotel Reservation Application is a Java-based console application designed to manage hotel room bookings and customer reservations.

The application enables customers to create accounts, search available rooms, reserve rooms, and view reservation details. It also provides administrative features for managing rooms, customers, and reservations.

This project demonstrates the practical implementation of Core Java concepts including Object-Oriented Programming (OOP), Collections Framework, Exception Handling, Regular Expressions, Date Handling, Enumerations, and the Singleton Design Pattern.

---

## Features

### Customer Management

* Create customer accounts
* Store customer information
* Validate email addresses using Regular Expressions
* Retrieve customer details using email

### Room Management

* Add hotel rooms
* Support both free and paid rooms
* Maintain unique room numbers
* Support room types:

    * SINGLE
    * DOUBLE

### Reservation Management

* Search available rooms
* Reserve rooms for customers
* View customer reservations
* Prevent duplicate room bookings
* Track room occupancy

### Recommended Room Search

* Suggest alternative rooms when no rooms are available
* Automatically search using dates 7 days after the requested dates
* Display available recommended rooms

### Administrative Functions

* View all customers
* View all rooms
* View all reservations
* Add new rooms

### Exception Handling

* Handle invalid user input
* Handle invalid date formats
* Prevent application crashes
* Display meaningful error messages

---

## Technologies Used

### Programming Language

* Java 11

### Development Tools

* IntelliJ IDEA
* Git
* GitHub

### Core Java Concepts

* Object-Oriented Programming (OOP)
* Inheritance
* Polymorphism
* Encapsulation
* Interfaces
* Collections Framework
* Exception Handling
* Regular Expressions
* Date and Calendar API
* Singleton Design Pattern

---

## Project Structure

HotelReservationApplication

├── src

│   ├── api

│   │   ├── AdminResource.java

│   │   └── HotelResource.java

│   │

│   ├── model

│   │   ├── Customer.java

│   │   ├── FreeRoom.java

│   │   ├── IRoom.java

│   │   ├── Reservation.java

│   │   ├── Room.java

│   │   └── RoomType.java

│   │

│   ├── service

│   │   ├── CustomerService.java

│   │   └── ReservationService.java

│   │

│   └── ui

│       └── MainMenu.java

│

└── README.md

---

## Application Workflow

### Step 1: Create Customer Account

Users create an account by providing:

* Email Address
* First Name
* Last Name

### Step 2: Search Available Rooms

Users enter:

* Check-In Date
* Check-Out Date

The system searches and displays available rooms.

### Step 3: Reserve a Room

Users select a room and create a reservation.

### Step 4: View Reservations

Users can view all reservations associated with their account.

### Step 5: Administrative Operations

Administrators can:

* View customers
* View rooms
* View reservations
* Add rooms

---

## Main Menu

1. Find and reserve a room

2. See my reservations

3. Create an account

4. Admin

5. Exit

---

## Admin Menu

1. View all customers

2. View all rooms

3. View all reservations

4. Add a room

5. Back to main menu

---

## Key Concepts Demonstrated

* Object-Oriented Programming (OOP)
* Interfaces and Polymorphism
* Inheritance
* Encapsulation
* Singleton Design Pattern
* Collections Framework
* HashMap
* ArrayList
* Date Handling
* Regular Expressions
* Exception Handling
* Enumerations
* Console-Based Application Development

---

## Project Outcome

The application successfully:

* Creates customer accounts
* Stores room information
* Searches available rooms
* Books hotel rooms
* Displays reservation details
* Prevents duplicate bookings
* Recommends alternative room availability
* Handles invalid input gracefully

---

## Project Status

Completed Successfully

The application fulfills all functional requirements, including customer management, room management, reservation processing, room recommendations, and administrative operations.

---

## Author

### N. Sai Ganesh Yadav

B.Tech – Computer Science and Engineering

Java Developer | Full Stack Java Learner

GitHub:
https://github.com/Saiganesh-22
