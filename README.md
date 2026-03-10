# AUTO_FRONT_POM_FACTORY

Proyecto de automatización de pruebas frontend para Budget Management App usando Serenity BDD + Cucumber + Page Object Model con Page Factory.

## Prerrequisitos

- Java 17
- Google Chrome (última versión estable)
- Docker Desktop
- Gradle 8+ (o usar el wrapper incluido)

## Levantar la aplicación

```bash
docker compose up --build
```

Servicios disponibles tras el arranque:

| Servicio         | URL                          |
|------------------|------------------------------|
| Frontend         | http://localhost:3000        |
| Auth API         | http://localhost:8083/api    |
| Transactions API | http://localhost:8081/api    |
| Reports API      | http://localhost:8082/api    |

## Ejecutar los tests

```powershell
.\gradlew clean test aggregate
```

Para ejecutar por tag:

```powershell
.\gradlew clean test aggregate -Dcucumber.filter.tags="@smoke"
```

## Ver el reporte

El reporte se genera automáticamente al finalizar. Ábrelo en:

```
target/site/serenity/index.html
```

## Estructura del proyecto

```
AUTO_FRONT_POM_FACTORY/
├── build.gradle                          # Dependencias y configuración de Gradle
├── serenity.conf                         # Configuración de Serenity y WebDriver
└── src/
    └── test/
        ├── java/
        │   └── com/automation/
        │       ├── pages/
        │       │   ├── LoginPage.java         # POM de la pantalla de login
        │       │   ├── RegisterPage.java      # POM del formulario de registro
        │       │   └── DashboardPage.java     # POM del dashboard y transacciones
        │       ├── runner/
        │       │   └── CucumberTestRunner.java  # Runner JUnit + Serenity
        │       └── stepdefinitions/
        │           ├── Hooks.java                       # Registro automático del usuario antes de los tests
        │           └── TransactionStepDefinitions.java  # Glue entre Gherkin y Page Objects
        └── resources/
            └── features/
                └── budget_management.feature  # Escenarios en Gherkin (español)
```

## Credenciales

Las credenciales se pasan como propiedades del sistema al ejecutar los tests.

**PowerShell (Windows):**
```powershell
.\gradlew clean test aggregate "-Dtest.email=tu@email.com" "-Dtest.password=tuPassword"
```

**Bash / CMD:**
```bash
./gradlew clean test aggregate -Dtest.email=tu@email.com -Dtest.password=tuPassword
```
