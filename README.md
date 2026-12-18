
# 🍔 FastBite Order Manager

<p align="right">
  <b>English</b> | <a href="./README.es.md">Español</a>
</p>

A JavaFX desktop application for managing fast-food orders, developed as an academic project focused on software design and object-oriented programming.

![Java](https://img.shields.io/badge/Java-17-cba6f7?style=flat-square&logo=openjdk&logoColor=1e1e2e)
![JavaFX](https://img.shields.io/badge/JavaFX-21-89b4fa?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-3.8.5-f5c2e7?style=flat-square&logo=apachemaven&logoColor=1e1e2e)
![Architecture](https://img.shields.io/badge/Architecture-MVC-a6e3a1?style=flat-square)

## 📚 Academic Context

- **University:** Pontificia Universidad Javeriana
- **Degree:** Systems Engineering
- **Course:** Software Analysis and Design
- **Academic Period:** 2026-10
- **Project Type:** Academic project

## ✨ Features

- Register customer orders.
- Select products from a predefined catalog.
- Validate customer information and quantities.
- Display registered orders.
- Remove selected orders.
- Calculate order subtotals and the accumulated total.

Orders are stored in memory during application execution.

## 🛠️ Technologies

- Java
- JavaFX
- Apache Maven
- Maven Wrapper
- Object-Oriented Programming

## 🏗️ Software Architecture

The application follows the Model-View-Controller (MVC) architectural pattern to separate presentation, application coordination and data management.

| Component | Responsibility |
| --- | --- |
| `PedidoView` | Builds the graphical interface and handles user interactions. |
| `PedidoController` | Validates inputs and coordinates operations between the view and the model. |
| `GestorPedidos` | Manages the product catalog, orders and accumulated total. |
| `Pedido` | Represents individual orders and calculates their subtotals. |
| `MainApp` | Initializes and connects the MVC components. |

## 📐 Design Principles

The project explores the following software design principles and GRASP patterns:

- **Single Responsibility Principle:** Responsibilities are distributed among model, controller and view classes.
- **Controller:** `PedidoController` coordinates system operations.
- **Creator:** `GestorPedidos` creates and manages order instances.
- **Information Expert:** Order calculations are assigned to classes that own the required information.
- **Low Coupling:** The view interacts with the controller instead of directly managing the order collection.
- **Constructor Injection:** Dependencies are provided through constructors.

## 📂 Project Structure

```
src/main/
├── java/
│   ├── co/edu/javeriana/fastbiteordermanager/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── view/
│   │   └── MainApp.java
│   └── module-info.java
└── resources/
```

## 🚀 Getting Started

### Requirements

- JDK 21 recommended.
- Git.

The project targets Java 17 and uses JavaFX 21. Maven Wrapper is included in the repository.

### Clone the repository

```bash
git clone https://github.com/Isa21087/fastbite-order-manager-javafx.git
cd fastbite-order-manager-javafx
```

### Build

On macOS or Linux:

```bash
sh ./mvnw clean compile
```

### Run

```bash
sh ./mvnw javafx:run
```

On Windows:

```powershell
.\mvnw.cmd javafx:run
```

## 🎯 Learning Objectives

- Apply object-oriented programming concepts.
- Understand responsibility assignment in software design.
- Implement a desktop application using MVC.
- Explore SOLID principles and GRASP patterns.
- Separate presentation from business logic.

---

Developed as part of the Systems Engineering program at Pontificia Universidad Javeriana.
