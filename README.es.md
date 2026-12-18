
<p align="right">
  <a href="./README.md">English</a> | <b>Español</b>
</p>

# 🍔 FastBite Order Manager

Aplicación de escritorio desarrollada con JavaFX para gestionar pedidos de comida rápida, creada como proyecto académico enfocado en el diseño de software y la programación orientada a objetos.

![Java](https://img.shields.io/badge/Java-17-cba6f7?style=flat-square&logo=openjdk&logoColor=1e1e2e)
![JavaFX](https://img.shields.io/badge/JavaFX-21-89b4fa?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-3.8.5-f5c2e7?style=flat-square&logo=apachemaven&logoColor=1e1e2e)
![Architecture](https://img.shields.io/badge/Architecture-MVC-a6e3a1?style=flat-square)

## 📚 Contexto académico

- **Universidad:** Pontificia Universidad Javeriana
- **Carrera:** Ingeniería de Sistemas
- **Asignatura:** Análisis y Diseño de Software
- **Periodo académico:** 2026-10
- **Tipo de proyecto:** Académico

## ✨ Funcionalidades

- Registrar pedidos de clientes.
- Seleccionar productos de un catálogo predefinido.
- Validar la información del cliente y las cantidades.
- Visualizar los pedidos registrados.
- Eliminar pedidos seleccionados.
- Calcular los subtotales y el total acumulado.

Los pedidos se almacenan en memoria durante la ejecución de la aplicación.

## 🛠️ Tecnologías

- Java
- JavaFX
- Apache Maven
- Maven Wrapper
- Programación orientada a objetos

## 🏗️ Arquitectura de software

La aplicación sigue el patrón arquitectónico Modelo-Vista-Controlador (MVC) para separar la presentación, la coordinación de operaciones y la gestión de datos.

| Componente | Responsabilidad |
| --- | --- |
| `PedidoView` | Construye la interfaz gráfica y gestiona las interacciones del usuario. |
| `PedidoController` | Valida las entradas y coordina las operaciones entre la vista y el modelo. |
| `GestorPedidos` | Gestiona el catálogo de productos, los pedidos y el total acumulado. |
| `Pedido` | Representa un pedido individual y calcula su subtotal. |
| `MainApp` | Inicializa y conecta los componentes MVC. |

## 📐 Principios de diseño

El proyecto explora los siguientes principios de diseño de software y patrones GRASP:

- **Single Responsibility Principle:** Distribución de responsabilidades entre las clases del modelo, la vista y el controlador.
- **Controller:** `PedidoController` coordina las operaciones del sistema.
- **Creator:** `GestorPedidos` crea y administra las instancias de los pedidos.
- **Information Expert:** Los cálculos se asignan a las clases que poseen la información necesaria.
- **Low Coupling:** La vista interactúa con el controlador sin gestionar directamente la colección de pedidos.
- **Inyección por constructor:** Las dependencias se proporcionan mediante los constructores.

## 📂 Estructura del proyecto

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

## 🚀 Instalación y ejecución

### Requisitos

- JDK 21 recomendado.
- Git.

El proyecto utiliza Java 17 como versión objetivo y JavaFX 21. Maven Wrapper está incluido en el repositorio.

### Clonar el repositorio

```bash
git clone https://github.com/Isa21087/fastbite-order-manager-javafx.git
cd fastbite-order-manager-javafx
```

### Compilar

En macOS o Linux:

```bash
sh ./mvnw clean compile
```

### Ejecutar

```bash
sh ./mvnw javafx:run
```

En Windows:

```powershell
.\mvnw.cmd javafx:run
```

## 🎯 Objetivos de aprendizaje

- Aplicar conceptos de programación orientada a objetos.
- Comprender la asignación de responsabilidades en el diseño de software.
- Implementar una aplicación de escritorio mediante MVC.
- Explorar principios SOLID y patrones GRASP.
- Separar la presentación de la lógica de negocio.

---

Desarrollado como parte del programa de Ingeniería de Sistemas de la Pontificia Universidad Javeriana.
