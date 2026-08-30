# Library Management System — SOLID Principles

## 1. Problem Statement

Develop a **Library Management System** that manages various types of library items such as **Books, CDs, and DVDs**.

Each library item should have:

- A **title**
- A **unique identifier**
- A **type-specific property**
  - For example, an author for a Book
  - Other relevant properties for CDs and DVDs

The system should provide the following functionality:

- Allow users to **check out library items**
- Calculate **late fees based on the type of item**
- Determine the **total value of all items in the library**

The primary goal of this implementation is to design the system using **SOLID principles** so that the code is:

- Maintainable
- Extensible
- Flexible
- Testable
- Loosely coupled
- Easy to modify when new types of library items or features are introduced

## 2. SOLID Principles Applied

This project will demonstrate the following SOLID principles:

### S — Single Responsibility Principle (SRP)

Each class should have **one responsibility** and only one reason to change.

### O — Open/Closed Principle (OCP)

The system should be **open for extension but closed for modification**.

For example, adding a new library item such as `Magazine` should not require modifying existing item classes.

### L — Liskov Substitution Principle (LSP)

Objects of child classes should be replaceable wherever their parent abstraction is expected without breaking the system.

### I — Interface Segregation Principle (ISP)

Classes should not be forced to implement methods that they do not need.

### D — Dependency Inversion Principle (DIP)

High-level modules should depend on **abstractions rather than concrete implementations**.

For example:

```text
LateFeeCalculator
        |
        v
LateFeeCalculatable
        ^
        |
   +----+----+----+
   |    |    |    |
 Book  CD   DVD  ...
