# Vehicle Management System

## A. Project Overview

This project implements a **Vehicle Management System** to demonstrate key Object-Oriented Programming principles in Java: inheritance, composition, aggregation, and abstraction.

The system models different types of vehicles (`Car`, `Motorcycle`, `Truck`) that share common behavior through an abstract `Vehicle` superclass. Each vehicle can be associated with a `Driver`. The design allows one driver to be associated with multiple vehicles (aggregation), while each vehicle holds a reference to its driver (composition).

**Key OOP concepts used:**
- **Abstraction**: Abstract `Vehicle` class with abstract methods `startEngine()` and `stopEngine()`.
- **Inheritance**: `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and override methods.
- **Composition & Aggregation**: Vehicles contain a `Driver` reference; a single `Driver` can be shared across vehicles.
- **Polymorphism**: An array of `Vehicle` references holds different subclass objects, and methods are called polymorphically.
- **Encapsulation**: Fields are `private`/`protected` with controlled access.

## B. Class Hierarchy

```text
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver (associated with Vehicle)

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
