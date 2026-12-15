# Slip 12 — Car Decorator (SportsCar & LuxuryCar)

## Question
Write a Java Program to implement Decorator Pattern for interface `Car` to define the `assemble()` method and then decorate it to Sports car and Luxury Car.

## Design Pattern Used
- **Pattern Name:** Decorator Pattern (Structural)
- **Intent:** Dynamically add responsibilities/features to a `Car` object by wrapping it in decorator objects.
- **Why this pattern:** Instead of creating separate subclasses for every combination (`SportsLuxuryCar`, etc.), decorators can be stacked in any order around `BasicCar`.

## Participants
- **Component:** `Car` (in `DecoratorPatternTest.java`)
- **Concrete Component:** `BasicCar` (in `DecoratorPatternTest.java`)
- **Decorator:** `CarDecorator` (in `DecoratorPatternTest.java`)
- **Concrete Decorators:** `SportsCar` (in `DecoratorPatternTest.java`), `LuxuryCar` (in `DecoratorPatternTest.java`)
- **Client:** `DecoratorPatternTest` (`DecoratorPatternTest.java`)

## UML Class Diagram
```mermaid
classDiagram
    class Car {
        <<interface>>
        +assemble() void
    }
    class BasicCar {
        +assemble() void
    }
    class CarDecorator {
        #Car car
        +assemble() void
    }
    class SportsCar {
        +assemble() void
    }
    class LuxuryCar {
        +assemble() void
    }
    Car <|.. BasicCar
    Car <|.. CarDecorator
    CarDecorator o--> Car
    CarDecorator <|-- SportsCar
    CarDecorator <|-- LuxuryCar
```

## How to Run
```bash
cd PracticalSlips/SADP_Java/Slip12
javac DecoratorPatternTest.java
java DecoratorPatternTest
```

## Verified Output
```text
=== Car Decorator Pattern Demo ===
Basic Car. Adding features of Sports Car.
Basic Car. Adding features of Luxury Car. Adding features of Sports Car.
```

## Viva Questions & Answers
1. **Why does `CarDecorator` both implement `Car` and contain a `Car` reference?**
   Implementing `Car` keeps the same type for clients; holding a `Car` reference allows delegating to the wrapped component before/after adding new behavior.
2. **Can decorators be nested multiple levels?**
   Yes, e.g., `new SportsCar(new LuxuryCar(new BasicCar()))` adds both Luxury and Sports features dynamically.
3. **Which SOLID principle does Decorator support?**
   Open/Closed Principle — `BasicCar` is open for extension via decorators without modifying its source code.
4. **How is Decorator different from Proxy?**
   Decorator focuses on adding/enhancing behavior, while Proxy controls access to an object.
