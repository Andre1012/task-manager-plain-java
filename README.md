<div align="center">

# 📝 Task Manager - Java

**Aplicación de gestión de tareas desarrollada con Java tradicional, sin frameworks ni bibliotecas externas.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-Aprendizaje-blue?style=for-the-badge)
![Sin dependencias](https://img.shields.io/badge/Dependencias-Ninguna-success?style=for-the-badge)

</div>

---

## 📖 Descripción

Este proyecto forma parte de mi proceso de aprendizaje de desarrollo backend con Java. Su objetivo es aplicar conceptos fundamentales de programación orientada a objetos y explorar principios de diseño de software como la **separación de responsabilidades**, el **bajo acoplamiento** y la **inyección de dependencias**.

Además, esta implementación sirve como punto de partida para comprender posteriormente cómo **Spring Boot** facilita la administración de componentes y dependencias dentro de una aplicación.

## 📑 Tabla de contenido

- [Características](#-características)
- [Tecnologías y herramientas](#-tecnologías-y-herramientas)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Arquitectura y funcionamiento](#-arquitectura-y-funcionamiento)
- [Conceptos de Java aplicados](#-conceptos-de-java-aplicados)
- [Ejecución del proyecto](#-ejecución-del-proyecto)
- [Limitaciones actuales](#-limitaciones-actuales)
- [Próximos pasos](#-próximos-pasos)

## ✨ Características

- ✅ Crear tareas.
- 📋 Consultar todas las tareas registradas.
- 🔍 Buscar tareas mediante su identificador.
- ☑️ Marcar tareas como completadas.
- 💾 Almacenar tareas temporalmente en memoria mediante un `ArrayList`.

## 🛠️ Tecnologías y herramientas

| Tecnología | Uso |
|---|---|
| **Java** | Lenguaje de programación. |
| **ArrayList** | Estructura de datos utilizada para almacenar las tareas. |
| **IntelliJ IDEA** | Entorno de desarrollo. |

## 📂 Estructura del proyecto

El proyecto está organizado en diferentes clases y paquetes, procurando mantener responsabilidades específicas:

```text
       src/
        └── com/taskmanager/
            ├── Main.java
            ├── model/
            │   └── Task.java
            ├── repository/
            │   ├── TaskRepository.java
            │   └── InMemoryTaskRepository.java
            └── service/
                └── TaskService.java
```

### 🧩 Componentes principales

| Componente | Responsabilidad |
|---|---|
| `Main` | Punto de entrada de la aplicación. Crea las dependencias e inicia las operaciones. |
| `Task` | Modelo que representa una tarea, con sus atributos y comportamientos. |
| `TaskRepository` | Interfaz que define las operaciones disponibles para almacenar y consultar tareas. |
| `InMemoryTaskRepository` | Implementación del repositorio que utiliza un `ArrayList` como almacenamiento. |
| `TaskService` | Gestiona las operaciones de negocio relacionadas con las tareas. |

## 🏗️ Arquitectura y funcionamiento

Se utiliza una organización por responsabilidades para evitar concentrar toda la lógica de la aplicación en una sola clase.

El flujo general de ejecución es:

```text
Main
  |
  v
TaskService
  |
  v
TaskRepository
  |
  v
InMemoryTaskRepository
  |
  v
ArrayList<Task>
```

### 1️⃣ Modelo (`Task`)

Representa una tarea mediante los siguientes atributos:

- `id`: identificador de la tarea.
- `title`: título o descripción.
- `completed`: indica si la tarea ha sido completada.

### 2️⃣ Repository (`TaskRepository`)

Define mediante una interfaz las operaciones de almacenamiento y consulta:

- `save()`
- `findAll()`
- `findById()`

> 💡 Al utilizar una interfaz, el servicio depende de un contrato y no directamente de una implementación específica.

### 3️⃣ Implementación del Repository (`InMemoryTaskRepository`)

Implementa el contrato `TaskRepository` y administra las tareas utilizando un `ArrayList`.

Esta separación permite incorporar otras implementaciones de almacenamiento sin modificar directamente la lógica de negocio.

### 4️⃣ Service (`TaskService`)

Contiene las operaciones principales de la aplicación:

- Crear tareas.
- Consultar todas las tareas.
- Completar una tarea.

Recibe una dependencia de tipo `TaskRepository` mediante su constructor, en lugar de crear directamente una implementación del repositorio.

### 5️⃣ Main

Es el punto de entrada del programa. Se encarga de crear manualmente las instancias necesarias y proporcionar las dependencias correspondientes al servicio.

## 🎓 Conceptos de Java aplicados

Este proyecto permitió poner en práctica y comprender los siguientes conceptos:

| Concepto | Descripción |
|---|---|
| **Programación orientada a objetos** | Organización del programa mediante clases y objetos. |
| **Encapsulamiento** | Protección y administración del estado de los objetos. |
| **Interfaces** | Definición de contratos que pueden tener diferentes implementaciones. |
| **Polimorfismo** | Utilización de distintas implementaciones mediante un mismo tipo de referencia. |
| **Separación de responsabilidades** | Distribución de las tareas del programa entre componentes específicos. |
| **Acoplamiento** | Comprensión de la relación y dependencia entre clases. |
| **Inyección de dependencias** | Suministro de objetos necesarios mediante constructores. |
| **Principio de inversión de dependencias (DIP)** | Dependencia de abstracciones en lugar de implementaciones concretas. |

## 🚀 Ejecución del proyecto

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/Andre1012/task-manager-plain-java.git
   ```

2. Abrir el proyecto en **IntelliJ IDEA**.

3. Ejecutar la clase `Main.java`.

> ℹ️ No se requiere una base de datos ni configuración adicional de frameworks para ejecutar esta versión.

## ⚠️ Limitaciones actuales

- Las tareas se almacenan únicamente en memoria.
- La información se pierde al finalizar la ejecución.
- No cuenta con una interfaz gráfica ni endpoints HTTP.
- No incorpora persistencia en una base de datos.

Estas limitaciones corresponden al alcance inicial del ejercicio, cuyo propósito principal es comprender los fundamentos de Java y la organización de una aplicación.

## 🔮 Próximos pasos

Este proyecto representa la primera etapa de un ejercicio de aprendizaje que continuará con una segunda implementación utilizando **Spring Boot**.

El objetivo será transformar esta aplicación en una API REST y comprender cómo el framework facilita aspectos como:

- [ ] Inversión de control (IoC).
- [ ] Administración de Beans.
- [ ] Inyección automática de dependencias.
- [ ] Manejo de solicitudes HTTP.
- [ ] Arquitectura de aplicaciones backend.

---

<div align="center">

**Proyecto desarrollado como parte de mi proceso de aprendizaje de Java y desarrollo backend.** ☕

</div>
