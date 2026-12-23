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

~~~text
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver (associated with Vehicle)
~~~

- **Vehicle** (abstract superclass):
  - Fields: `brand` (`protected`), `year` (`protected`), `driver` (`private`)
  - Constructor: `Vehicle(String brand, int year)`
  - Abstract methods: `startEngine()`, `stopEngine()`
  - Concrete method: `displayInfo()`
  - Association methods: `setDriver()`, `getDriver()`, `displayDriverInfo()`
- **Car** (subclass): `doors` (`int`), `fuelType` (`String`), calls `super(brand, year)`, overrides `startEngine()` and `stopEngine()`.
- **Motorcycle** (subclass): `hasSidecar` (`boolean`), calls `super(brand, year)`, overrides `startEngine()` and `stopEngine()`.
- **Truck** (subclass): `capacity` (`double`), `numAxles` (`int`), calls `super(brand, year)`, overrides `startEngine()` and `stopEngine()`.
- **Driver**: `name`, `licenseNumber`, method `displayDriverInfo()`.

## C. Instructions to Compile and Run

~~~bash
cd src
javac *.java
java Main
~~~

## D. Screenshots

![Program Output](docs/screenshots/screenshots.png)

## E. Reflection Section

Inheritance made the code simpler because brand and year were written only once in the Vehicle class, and all subclasses inherited them. This reduced duplication.

Method overriding allowed each vehicle to have its own engine start and stop behavior. The car, motorcycle, and truck print different messages even though the method names are the same.

I used protected for brand and year so subclasses could access them. Other fields I left private. At first I was confused about the difference, but it became clearer after testing. I also had to add a null check for the driver so the program wouldn’t crash if no driver was assigned.
