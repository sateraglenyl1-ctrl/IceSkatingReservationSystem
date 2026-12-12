# Ice Skating Reservation System

**OOP Final Project – Ice Skating Reservation and Ticketing System**

## Project Description

The Ice Skating Reservation System is a Java console-based application that allows customers to reserve ice skating sessions by selecting a ticket package, choosing an available schedule, and specifying the number of participants.

The system manages reservations, tracks available slots, calculates total payment, displays reservation details, and allows customers to cancel existing reservations.

## Features

- View available ticket packages and their prices.
- View available skating schedules and remaining slots.
- Book an ice skating session.
- Generate a unique reservation number.
- Calculate the total amount based on the selected ticket package and number of participants.
- View reservation details.
- Cancel an existing reservation.
- Automatically update schedule availability after booking or cancellation.
- Validate user input and prevent invalid reservations.

## Ticket Packages

| Ticket Package | Price | Description |
|---|---:|---|
| 2-Hour Pass | ₱300.00 | Unlimited skating access for the selected 2-hour session. |
| Unlimited Skating Pass | ₱500.00 | Unlimited skating access during the selected 2-hour session. |

## Available Schedules

- 10:00 AM – 12:00 PM
- 12:00 PM – 2:00 PM
- 2:00 PM – 4:00 PM
- 4:00 PM – 6:00 PM
- 6:00 PM – 8:00 PM

Each schedule has a limited number of available slots.

## Object-Oriented Programming Concepts

- **Encapsulation** – Uses private attributes and public getter methods to protect and access data.
- **Inheritance** – `TwoHourPass` and `UnlimitedPass` inherit from the abstract `SkatingPass` class.
- **Abstraction** – Uses an abstract parent class and abstract method to define common ticket behavior.
- **Polymorphism** – Uses a parent class reference to handle different skating pass subclasses.
- **Interface** – The `Schedule` class implements the `Reservable` interface to handle booking and cancellation operations.

The project also uses classes, constructors, arrays, methods, conditional statements, and loops.

## Technologies Used

- Java
- Visual Studio Code
- Git and GitHub

## Project Structure

```text
src/
├── app/
│   └── Main.java
├── contracts/
│   └── Reservable.java
└── model/
    ├── Reservation.java
    ├── Schedule.java
    ├── SkatingPass.java
    ├── TwoHourPass.java
    └── UnlimitedPass.java
```

## How to Run

1. Clone or download this repository.
2. Open the project folder in Visual Studio Code or a Java-supported IDE.
3. Make sure Java JDK is installed and configured.
4. Compile the source files:

```bash
javac -d out src/app/Main.java src/contracts/Reservable.java src/model/*.java
```

5. Run the application:

```bash
java -cp out app.Main
```

## Data Storage

The system uses arrays to temporarily store reservations and manage schedule availability while the application is running. Reservation records are not permanently saved and will reset when the application is closed.

## Project Information

- **Course:** IT-OOPROG21
- **Section:** BSIT-2E
- **Project Type:** Object-Oriented Programming Final Project
- **Programming Language:** Java

## Group Members and Contributions

| Member | Contributions |
|---|---|
| Glenyl E. Satera | Project development, main application workflow, reservation management, and OOP implementation. |
| Andrew Destacamento | Project development, booking and reservation features, testing, and documentation. |

*Update these contribution descriptions if they don't accurately reflect each member's actual work.*

## GitHub Repository

[IceSkatingReservationSystem](https://github.com/sateraglenyl1-ctrl/IceSkatingReservationSystem)
