<div align="center">

# 📚 Learning Notes - Task Manager (Java tradicional)

**Preguntas, conceptos y aprendizajes del desarrollo de la primera versión de Task Manager, sin frameworks.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Enfoque-POO-blue?style=for-the-badge)
![Notas](https://img.shields.io/badge/Tipo-Notas_de_aprendizaje-8A2BE2?style=for-the-badge)

</div>

---

Este documento reúne las preguntas, conceptos y aprendizajes que surgieron durante el desarrollo de la primera versión de Task Manager utilizando **Java tradicional**, sin frameworks.

El objetivo fue comprender cómo organizar una aplicación, separar responsabilidades y administrar las dependencias entre clases antes de introducir herramientas como **Spring Boot**.

---

## 📑 Índice

1. [¿Por qué utilizar una arquitectura por capas?](#1-por-qué-utilizar-una-arquitectura-por-capas)
2. [¿Por qué no utilizar una sola clase como Agenda?](#2-por-qué-no-utilizar-una-sola-clase-como-agenda)
3. [¿Cuál es la responsabilidad de cada clase?](#3-cuál-es-la-responsabilidad-de-cada-clase)
4. [¿Por qué utilizar una interfaz en Repository?](#4-por-qué-utilizar-una-interfaz-en-repository)
5. [¿En qué ayuda la interfaz al Service?](#5-en-qué-ayuda-la-interfaz-al-service)
6. [¿Por qué Service necesita una instancia de Repository?](#6-por-qué-service-necesita-una-instancia-de-repository)
7. [¿Qué diferencia existe entre los métodos de Service y Repository?](#7-qué-diferencia-existe-entre-los-métodos-de-service-y-repository)
8. [¿Cómo se administran las dependencias manualmente desde Main?](#8-cómo-se-administran-las-dependencias-manualmente-desde-main)
9. [¿Qué papel tiene Main dentro de la aplicación?](#9-qué-papel-tiene-main-dentro-de-la-aplicación)
10. [Conceptos y principios de diseño aprendidos](#10-conceptos-y-principios-de-diseño-aprendidos)

---

## 1. ¿Por qué utilizar una arquitectura por capas?

### ❓ Pregunta inicial

¿Por qué dividir una aplicación en diferentes clases y capas en lugar de tener todo el código dentro de una misma clase?

### 💬 Explicación

Una arquitectura por capas permite organizar una aplicación de acuerdo con las responsabilidades que tiene cada componente.

En nuestro proyecto identificamos principalmente las siguientes responsabilidades:

| Capa | Responsabilidad |
|---|---|
| **Model** | Representa los datos y el estado de una entidad. |
| **Repository** | Administra las operaciones relacionadas con el almacenamiento y consulta de datos. |
| **Service** | Contiene la lógica de negocio y coordina las operaciones necesarias para cumplir una funcionalidad. |
| **Main** | Funciona como punto de entrada de la aplicación y permite ejecutar las operaciones. |

Cada clase tiene una responsabilidad definida y se comunica con las demás cuando necesita utilizar sus funcionalidades.

### 🤔 ¿Esta arquitectura es propia de Spring?

No. La arquitectura por capas no es una característica exclusiva de Spring Boot ni de ningún framework.

Es una forma de organizar el software que puede implementarse utilizando Java tradicional, sin dependencias externas.

En nuestro primer proyecto construimos manualmente esta separación:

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
```

Posteriormente, Spring Boot podrá facilitarnos la administración de estos componentes, pero la arquitectura y la separación de responsabilidades ya existían antes de utilizar el framework.

### 🎯 ¿Qué aprendí?

> [!TIP]
> La arquitectura por capas es una decisión de diseño que podemos aplicar independientemente de las herramientas utilizadas.
>
> Spring Boot no inventa esta organización; proporciona mecanismos que facilitan la creación, configuración y comunicación entre los componentes de una aplicación.

---

## 2. ¿Por qué no utilizar una sola clase como Agenda?

### ❓ Pregunta inicial

¿Por qué trabajar con una arquitectura por capas en lugar de tener únicamente un modelo, un Main y una clase llamada `Agenda` que contenga el `ArrayList` y todas las operaciones del Task Manager?

### 💬 Explicación

Una implementación con una clase `Agenda` no sería incorrecta.

Por ejemplo, podríamos tener una clase que almacene las tareas en un `ArrayList` y que implemente operaciones como:

- Crear una tarea.
- Consultar todas las tareas.
- Buscar una tarea por su ID.
- Completar una tarea.

Para una aplicación pequeña, esta solución puede ser suficiente y sencilla de mantener.

Sin embargo, conforme la aplicación crece, esa clase podría comenzar a acumular diferentes responsabilidades:

- Administrar el almacenamiento.
- Buscar y recuperar información.
- Aplicar reglas de negocio.
- Validar operaciones.
- Administrar nuevas funcionalidades.

Esto provoca que una misma clase tenga que encargarse de demasiadas cosas.

### ⚠️ ¿Qué problema buscamos evitar?

El principal problema es el **acoplamiento de responsabilidades**.

Si todas las operaciones se encuentran dentro de `Agenda`, cualquier modificación relacionada con el almacenamiento o la lógica de negocio podría obligarnos a modificar la misma clase.

En cambio, al separar las responsabilidades:

- `Task` representa una tarea.
- `InMemoryTaskRepository` administra su almacenamiento.
- `TaskService` coordina las operaciones y aplica la lógica de negocio.
- `Main` ejecuta la aplicación.

Podemos modificar una parte sin tener que modificar necesariamente todas las demás.

### 🎯 ¿Qué aprendí?

> [!TIP]
> Separar responsabilidades no significa crear más clases solamente por organización.
>
> Significa identificar qué hace cada componente y evitar que una clase concentre tareas que podrían evolucionar de manera independiente.

Esta separación facilita el mantenimiento, las pruebas y la incorporación de nuevas funcionalidades.

---

## 3. ¿Cuál es la responsabilidad de cada clase?

Para comprender la arquitectura fue importante identificar qué debía hacer cada clase y qué responsabilidades no le correspondían.

### 🧱 `Task.java` — Model

Representa una tarea dentro de la aplicación.

Sus atributos son:

```java
private Long id;
private String title;
private boolean completed;
```

Contiene sus constructores, getters y setters, además de su representación mediante `toString()`.

Su responsabilidad es representar el estado de una tarea, no administrar la lista completa ni ejecutar las operaciones del Task Manager.

### 📜 `TaskRepository.java` — Interface

Define el contrato de las operaciones de almacenamiento que necesita la aplicación.

```java
public interface TaskRepository {

    void save(Task task);

    List<Task> findAll();

    Task findById(Long id);
}
```

No define cómo se almacenan los datos. Únicamente establece qué operaciones debe proporcionar cualquier implementación del repositorio.

### 💾 `InMemoryTaskRepository.java` — Repository

Implementa la interfaz `TaskRepository`.

Utiliza un `ArrayList` para almacenar las tareas y proporciona las operaciones de guardar, consultar todas y buscar por ID.

Esta clase conoce los detalles de la implementación del almacenamiento.

### ⚙️ `TaskService.java` — Service

Contiene las operaciones que representan las funcionalidades de la aplicación.

Por ejemplo:

- `createTask()`
- `getAllTasks()`
- `completeTask()`

Utiliza el repositorio para acceder a los datos y coordina las operaciones necesarias para cumplir cada caso de uso.

### ▶️ `Main.java` — Punto de entrada

Crea los objetos necesarios para ejecutar la aplicación, establece sus dependencias y utiliza el servicio para realizar las operaciones.

También muestra los resultados en consola.

### 🎯 ¿Qué aprendí?

> [!TIP]
> Cada clase debe tener una responsabilidad clara.
>
> El hecho de que una clase necesite utilizar los métodos de otra no significa que ambas deban tener las mismas responsabilidades.

---

## 4. ¿Por qué utilizar una interfaz en Repository?

### ❓ Pregunta inicial

¿Por qué utilizar una interfaz `TaskRepository` en lugar de crear directamente una clase `InMemoryTaskRepository` y utilizarla desde `TaskService`?

### 💬 Explicación

Una interfaz define un **contrato** que establece qué operaciones debe implementar una clase, sin especificar cómo debe realizarlas.

En nuestro proyecto, `TaskRepository` establece tres operaciones:

```java
void save(Task task);

List<Task> findAll();

Task findById(Long id);
```

La clase `InMemoryTaskRepository` implementa ese contrato utilizando un `ArrayList`.

La ventaja es que podemos crear otras implementaciones que cumplan el mismo contrato.

Por ejemplo:

```text
TaskRepository
      |
      |-------------------------|
      |                         |
      v                         v
InMemoryTaskRepository    MySQLTaskRepository
```

Ambas clases podrían implementar las mismas operaciones, pero utilizando mecanismos de almacenamiento diferentes.

- `InMemoryTaskRepository` utiliza un `ArrayList`.
- `MySQLTaskRepository` podría utilizar una base de datos MySQL.

### 🔀 ¿Qué es el polimorfismo en este caso?

El polimorfismo permite trabajar con diferentes implementaciones mediante un mismo tipo de referencia.

Por ejemplo:

```java
TaskRepository repository =
    new InMemoryTaskRepository();
```

La variable tiene como tipo `TaskRepository`, pero el objeto que se está creando es una instancia de `InMemoryTaskRepository`.

Esto permite que el código que depende de la interfaz no tenga que conocer necesariamente la implementación concreta.

### 🎯 ¿Qué aprendí?

> [!TIP]
> Una interfaz permite establecer un contrato entre componentes y facilita sustituir una implementación por otra.

> [!NOTE]
> No es obligatorio utilizar una interfaz para cada clase. Tiene sentido cuando existe una abstracción útil, como en nuestro caso, donde queremos que la lógica de negocio no dependa directamente del mecanismo de almacenamiento.

---

## 5. ¿En qué ayuda la interfaz al Service?

### ❓ Pregunta inicial

¿Cómo beneficia al proyecto utilizar `TaskRepository` como interfaz, especialmente dentro de `TaskService`?

### 💬 Explicación

El beneficio principal es que `TaskService` depende de una **abstracción** y no de una implementación específica.

En lugar de declarar:

```java
private final InMemoryTaskRepository repository;
```

Utilizamos:

```java
private final TaskRepository taskRepository;
```

De esta manera, el servicio solamente conoce las operaciones que ofrece el contrato.

No necesita conocer cómo se almacenan las tareas ni si los datos se encuentran en un `ArrayList`, una base de datos o algún otro mecanismo.

### 🔄 ¿Qué sucede si cambia el almacenamiento?

Si posteriormente queremos utilizar MySQL, podríamos crear una nueva implementación:

```java
public class MySQLTaskRepository
        implements TaskRepository {
    // Implementación utilizando MySQL
}
```

Mientras esta clase implemente los métodos definidos en la interfaz, `TaskService` puede continuar trabajando con ella sin modificar su lógica interna.

Solamente tendríamos que proporcionar la nueva implementación cuando construyamos el servicio.

### 🎯 ¿Qué aprendí?

> [!TIP]
> La interfaz reduce el acoplamiento entre la lógica de negocio y la implementación del almacenamiento.

Esto se relaciona con el **principio de inversión de dependencias (DIP)**: los componentes de alto nivel no deberían depender directamente de detalles concretos, sino de abstracciones.

En nuestro proyecto, `TaskService` representa la lógica de negocio y `TaskRepository` representa la abstracción que necesita para acceder a los datos.

---

## 6. ¿Por qué Service necesita una instancia de Repository?

### ❓ Pregunta inicial

¿Por qué `TaskService` necesita recibir una instancia de `TaskRepository` para poder funcionar?

### 💬 Explicación

El servicio necesita acceder a los datos para realizar sus operaciones.

Por ejemplo, para consultar todas las tareas necesita que alguien le proporcione esa información. Para buscar una tarea por ID necesita utilizar un mecanismo que permita recuperarla.

Esas operaciones corresponden al repositorio.

Por esta razón, `TaskService` necesita tener acceso a un objeto que implemente `TaskRepository`.

En nuestro proyecto lo declaramos mediante un atributo:

```java
private final TaskRepository taskRepository;
```

Sin embargo, también necesitamos asignarle una instancia para que pueda utilizarlo.

### 🏗️ ¿Por qué utilizar inyección por constructor?

Lo hacemos mediante el constructor:

```java
public TaskService(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
}
```

Esto permite que la dependencia sea proporcionada desde fuera de la clase.

En lugar de que `TaskService` cree internamente su propio repositorio, recibe el objeto que necesita para funcionar.

### ✅ ¿Qué ventajas tiene?

- La dependencia queda explícita.
- El servicio no necesita conocer cómo se construye el repositorio.
- Podemos proporcionar diferentes implementaciones.
- Facilita realizar pruebas utilizando implementaciones alternativas.
- Al utilizar `final`, la dependencia no puede reasignarse después de construir el servicio.

### 🎯 ¿Qué aprendí?

> [!TIP]
> La inyección de dependencias consiste en proporcionar a un objeto las dependencias que necesita, en lugar de hacer que las cree por sí mismo.

En esta primera versión la realizamos manualmente mediante el constructor.

Más adelante, Spring Boot podrá encargarse de administrar y proporcionar estas dependencias automáticamente.

---

## 7. ¿Qué diferencia existe entre los métodos de Service y Repository?

### ❓ Pregunta inicial

Los métodos de `TaskService` utilizan los métodos de `TaskRepository`, pero ¿por qué necesitamos tener métodos en ambas clases?

Por ejemplo, en `completeTask()` el servicio utiliza `findById()` del repositorio, pero además realiza el cambio del estado de la tarea.

### 💬 Explicación

Aunque ambas clases trabajan con las mismas tareas, sus métodos tienen objetivos diferentes.

#### 💾 Repository: operaciones de acceso a datos

Su responsabilidad es proporcionar mecanismos para guardar, recuperar y consultar información.

En nuestro proyecto:

| Método | Responsabilidad |
|---|---|
| `save(Task task)` | Almacenar una tarea. |
| `findAll()` | Recuperar todas las tareas. |
| `findById(Long id)` | Buscar una tarea mediante su identificador. |

#### ⚙️ Service: operaciones de negocio

Su responsabilidad es representar las funcionalidades que ofrece la aplicación y coordinar las operaciones necesarias para realizarlas.

En nuestro proyecto:

| Método | Responsabilidad |
|---|---|
| `createTask()` | Crear una tarea y solicitar al repositorio que la almacene. |
| `getAllTasks()` | Solicitar al repositorio todas las tareas. |
| `completeTask()` | Buscar una tarea y cambiar su estado a completada. |

### 🔍 Ejemplo: `completeTask()`

Esta operación permite comprender la diferencia entre ambas capas.

El servicio utiliza el repositorio para encontrar la tarea:

```java
Task task = taskRepository.findById(id);
```

Una vez que obtiene la tarea, realiza la operación de negocio:

```java
if (task != null) {
    task.setCompleted(true);
}
```

El repositorio se encarga de encontrar la información, mientras que el servicio coordina la operación y aplica el cambio solicitado.

### 🤔 ¿Por qué no colocar `completeTask()` directamente en Repository?

Porque completar una tarea representa una funcionalidad del negocio, no solamente una operación de acceso a datos.

El repositorio no necesita conocer las reglas que determinan qué significa completar una tarea. Su responsabilidad es proporcionar los mecanismos para acceder a la información.

### 🧠 Un detalle importante de nuestra implementación

En esta primera versión utilizamos un `ArrayList` que almacena **referencias** a objetos `Task`.

Cuando `findById()` devuelve una tarea, devuelve una referencia al mismo objeto que se encuentra dentro de la lista.

Por eso, cuando el servicio ejecuta `task.setCompleted(true)`, el cambio también se refleja en el objeto almacenado en el `ArrayList`, sin necesitar llamar nuevamente a `save()`.

> [!IMPORTANT]
> Esto depende de cómo funciona nuestro almacenamiento en memoria. En una implementación con base de datos, la persistencia de los cambios tendría que gestionarse mediante el mecanismo correspondiente.

### 🎯 ¿Qué aprendí?

> [!TIP]
> **Repository** responde principalmente a *cómo accedemos a los datos*.
>
> **Service** responde a *qué operación o funcionalidad queremos realizar con esos datos*.

Que el servicio utilice los métodos del repositorio no significa que debamos duplicar sus responsabilidades. Cada capa tiene un propósito diferente.

---

## 8. ¿Cómo se administran las dependencias manualmente desde Main?

### ❓ Pregunta inicial

Al observar nuestro `Main`, podemos identificar que estamos creando manualmente las instancias de Repository y Service mediante `new`.

¿Por qué lo hacemos de esta manera?

### 💬 Explicación

Como todavía no utilizamos ningún framework, Java no administra automáticamente las dependencias de nuestra aplicación.

Por eso, nosotros mismos debemos crear los objetos y conectarlos.

Por ejemplo:

```java
TaskRepository repository =
    new InMemoryTaskRepository();

TaskService taskService =
    new TaskService(repository);
```

En estas dos instrucciones ocurren cosas importantes:

1. Creamos una instancia de `InMemoryTaskRepository`.
2. La guardamos en una variable cuyo tipo es `TaskRepository`.
3. Creamos una instancia de `TaskService`.
4. Le proporcionamos el repositorio mediante su constructor.

De esta manera, estamos realizando manualmente la **inyección de dependencias**.

### 🏛️ ¿Qué significa esto para la arquitectura?

La clase `Main` conoce las implementaciones concretas que necesita utilizar para construir la aplicación.

Es el lugar donde decidimos qué repositorio queremos utilizar y cómo conectar los objetos.

Por otro lado, `TaskService` no necesita saber quién creó el repositorio ni cómo se construyó.

### 🎯 ¿Qué aprendí?

> [!TIP]
> La inyección de dependencias no es algo exclusivo de Spring Boot.
>
> Podemos realizarla manualmente en Java utilizando constructores y referencias a objetos.

Spring Boot posteriormente nos permitirá automatizar gran parte de este proceso mediante su contenedor IoC.

---

## 9. ¿Qué papel tiene Main dentro de la aplicación?

### ❓ Pregunta inicial

Una vez que tenemos una instancia de `TaskService`, observamos que utilizamos sus métodos directamente desde `Main` y mostramos los resultados en consola.

¿Qué responsabilidad tiene entonces esta clase?

### 💬 Explicación

`Main` es el punto de entrada de nuestra aplicación.

En esta primera versión tiene dos responsabilidades principales:

#### 1️⃣ Construir y conectar los objetos

Creamos las instancias necesarias y proporcionamos sus dependencias.

```java
TaskRepository repository =
    new InMemoryTaskRepository();

TaskService taskService =
    new TaskService(repository);
```

#### 2️⃣ Ejecutar las operaciones de la aplicación

Utilizamos la instancia de `TaskService` para realizar las funcionalidades:

```java
taskService.createTask("Aprender Java");

taskService.createTask("Aprender Spring Boot");

taskService.completeTask(1L);

System.out.println(taskService.getAllTasks());
```

En este ejemplo, `Main` no necesita conocer cómo se almacenan las tareas ni cómo funciona internamente `completeTask()`.

Solamente utiliza las operaciones que ofrece el servicio y muestra sus resultados.

### 🎯 ¿Qué aprendí?

> [!TIP]
> `Main` permite iniciar la aplicación, construir sus componentes y coordinar su ejecución.

En nuestro caso también funciona como una interfaz sencilla mediante la consola, ya que es donde mostramos los resultados al usuario.

Esto permite mantener la lógica de negocio dentro de `TaskService`, en lugar de colocarla directamente en el punto de entrada.

---

## 10. Conceptos y principios de diseño aprendidos

Durante el desarrollo de esta primera versión aplicamos y comprendimos varios conceptos importantes.

| Concepto | Qué significa en este proyecto |
|---|---|
| **Programación orientada a objetos (POO)** | Organizamos el programa utilizando clases y objetos que representan entidades y componentes con responsabilidades específicas. |
| **Encapsulamiento** | Los atributos de `Task` se mantienen privados y se accede a ellos mediante métodos públicos, como getters y setters. Esto permite controlar cómo se consulta o modifica el estado de un objeto. |
| **Interfaces y polimorfismo** | Utilizamos `TaskRepository` como contrato para permitir diferentes implementaciones del almacenamiento. El servicio puede trabajar con cualquier objeto que cumpla ese contrato. |
| **Separación de responsabilidades** | Dividimos las operaciones de la aplicación entre Model, Repository, Service y Main. Cada componente tiene una función definida. |
| **Bajo acoplamiento** | Evitamos que `TaskService` dependa directamente de `InMemoryTaskRepository`. En su lugar, depende de la interfaz `TaskRepository`, lo que permite sustituir la implementación sin modificar la lógica del servicio. |
| **Inyección de dependencias (DI)** | Proporcionamos manualmente el repositorio al servicio mediante su constructor. Esto evita que el servicio tenga que crear internamente sus propias dependencias. |
| **Principio de responsabilidad única (SRP)** | Una clase debería tener una responsabilidad principal y una razón clara para cambiar. La separación de las operaciones de negocio, almacenamiento y ejecución ayuda a aplicar este principio. |
| **Principio de inversión de dependencias (DIP)** | Los componentes de alto nivel deberían depender de abstracciones y no de implementaciones concretas. En nuestro proyecto, `TaskService` depende de `TaskRepository` y no directamente de `InMemoryTaskRepository`. |

---

## 🏁 Conclusión

La primera versión de Task Manager fue importante porque nos permitió comprender cómo organizar una aplicación Java antes de utilizar un framework.

A través de su desarrollo entendimos que no basta con conseguir que un programa funcione: también es importante pensar cómo se distribuyen sus responsabilidades, cómo se comunican sus componentes y cómo podemos evitar dependencias innecesarias.

Uno de los aprendizajes más importantes fue comprender que una interfaz no es simplemente una estructura que debemos implementar por obligación, sino una herramienta que permite establecer contratos y desacoplar componentes.

También comprendimos que la inyección de dependencias puede realizarse manualmente y que la arquitectura por capas es independiente de Spring Boot.

Con esta base, pudimos avanzar a la segunda versión del proyecto utilizando Spring Boot y comenzar a entender qué problemas resuelve el framework, especialmente mediante su contenedor IoC y la administración automática de Beans y dependencias.

---

<div align="center">

**Proyecto relacionado:** Task Manager - Spring Boot 🍃

**Siguiente etapa de aprendizaje:** comprender cómo Spring Boot automatiza la creación de objetos, la inyección de dependencias y la administración de los componentes que construimos manualmente en esta primera versión.

</div>
