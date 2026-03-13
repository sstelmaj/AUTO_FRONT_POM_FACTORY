# AUTO_FRONT_POM_FACTORY

Automatización E2E del frontend utilizando el patrón **Page Object Model (POM) con Page Factory**. El proyecto cubre los flujos de autenticación de usuarios y gestión de tickets, integrando Serenity BDD con Cucumber para reportes detallados.

---

## Pre-requisitos

- Java 17+
- Gradle 8+
- Entorno Docker del repositorio [equipo-6-uruguay/infra](https://github.com/equipo-6-uruguay/infra) en ejecución (proporciona la aplicación bajo prueba).

---

## Stack tecnológico

| Componente        | Versión  |
|-------------------|----------|
| Serenity BDD      | 4.2.22   |
| Cucumber          | 7.20.1   |
| JUnit Platform    | 1.11.4   |
| Java              | 17       |

---

## Estructura de carpetas

```
AUTO_FRONT_POM_FACTORY/
├── src/
│   ├── main/
│   │   └── java/com/sistema/tickets/
│   │       └── pages/
│   │           ├── BasePage.java
│   │           ├── LoginPage.java
│   │           ├── RegistroPage.java
│   │           └── TicketPage.java
│   └── test/
│       ├── java/com/sistema/tickets/
│       │   ├── runners/
│       │   │   └── CucumberTestSuite.java
│       │   └── stepdefinitions/
│       │       ├── AuthStepDefinitions.java
│       │       ├── Hooks.java
│       │       └── TicketStepDefinitions.java
│       └── resources/
│           ├── features/
│           │   ├── auth.feature
│           │   └── tickets.feature
│           ├── junit-platform.properties
│           └── serenity.conf
└── build.gradle
```

### Descripción de los módulos principales

| Paquete / Carpeta    | Responsabilidad                                               |
|----------------------|---------------------------------------------------------------|
| `pages/`             | Page Objects con Page Factory (elementos y acciones de UI).  |
| `stepdefinitions/`   | Glue code que conecta los steps de Gherkin con las páginas.  |
| `runners/`           | Suite de ejecución de Cucumber con JUnit Platform.           |
| `features/`          | Escenarios BDD en lenguaje Gherkin.                          |

---

## Escenarios cubiertos

| Feature          | Escenario                                          |
|------------------|----------------------------------------------------|
| `auth.feature`   | Registro e inicio de sesión exitoso               |
| `tickets.feature`| Creación y eliminación exitosa de un ticket        |

---

## Ejecución

```bash
./gradlew clean test aggregate
```

---

## Reporte

Al finalizar la ejecución, el reporte HTML de Serenity queda disponible en:

```
target/site/serenity/index.html
```
