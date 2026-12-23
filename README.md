# Vehicle Management System

## A. Project Overview

This project implements a **Vehicle Management System** to demonstrate key Object-Oriented Programming principles in Java: inheritance, composition, aggregation, and abstraction.

The system models different types of vehicles (Car, Motorcycle, Truck) that share common behavior through an abstract `Vehicle` superclass. Each vehicle can be associated with a `Driver`. The design allows one driver to be associated with multiple vehicles (aggregation), while each vehicle holds a reference to its driver (composition).

**Key OOP concepts used:**
- **Abstraction**: Abstract `Vehicle` class with abstract methods `startEngine()` and `stopEngine()`.
- **Inheritance**: `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and override methods.
- **Composition & Aggregation**: Vehicles contain a `Driver` reference; a single `Driver` can be shared across vehicles.
- **Polymorphism**: An array of `Vehicle` references holds different subclass objects, and methods are called polymorphically.
- **Encapsulation**: Fields are private/protected with controlled access.

## B. Class Hierarchy
Vehicle (abstract)

├── Car

├── Motorcycle

└── TruckDriver (associated with Vehicle)Текст
- **Vehicle** (abstract superclass):
  - Fields: `brand` (protected), `year` (protected), `driver` (private)
  - Constructor: `Vehicle(String brand, int year)`
  - Abstract methods: `startEngine()`, `stopEngine()`
  - Concrete method: `displayInfo()`
  - Association methods: `setDriver()`, `getDriver()`, `displayDriverInfo()`

- **Car** (subclass):
  - Additional fields: `doors` (int), `fuelType` (String)
  - Constructor calls `super(brand, year)`
  - Overrides `startEngine()` and `stopEngine()`

- **Motorcycle** (subclass):
  - Additional field: `hasSidecar` (boolean)
  - Constructor calls `super(brand, year)`
  - Overrides `startEngine()` and `stopEngine()`

- **Truck** (subclass):
  - Additional fields: `capacity` (double), `numAxles` (int)
  - Constructor calls `super(brand, year)`
  - Overrides `startEngine()` and `stopEngine()`

- **Driver**:
  - Fields: `name`, `licenseNumber`
  - Method: `displayDriverInfo()`

**Access modifiers**:
- `protected` for `brand` and `year` so subclasses can access them.
- `private` for subclass-specific fields and the driver reference to enforce encapsulation.
- Public methods for controlled interaction.

**Overridden methods**:
Each subclass customizes engine start/stop behavior with vehicle-specific messages, demonstrating method overriding and polymorphism.

## C. Instructions to Compile and Run

```bash
# Compile all Java files
javac *.java

# Run the program
java Main(If the files are inside a src folder, first go into it: cd src)D. Screenshots(Screenshots of the program output will be added here after running the project.)E. Reflection SectionInheritance simplified the design by allowing common attributes (brand, year) and behavior (displayInfo) to be defined once in the Vehicle superclass. Subclasses only needed to implement their unique engine behaviors and additional fields, reducing code duplication and making the system easier to extend.Method overriding was essential for customizing behavior: each vehicle type can start and stop its engine differently while the main program treats them uniformly through the Vehicle reference. This polymorphism makes the array-based processing clean and extensible.Challenges with protected and default access modifiers included deciding the right visibility for fields. Using protected for brand and year allowed subclasses to access them directly in overridden methods, but required care to avoid breaking encapsulation. Private fields with getters provided safer encapsulation for subclass-specific data and the driver association. Handling null drivers safely was also important to prevent NullPointerException.

```bash
cd src
javac *.java
java Main
