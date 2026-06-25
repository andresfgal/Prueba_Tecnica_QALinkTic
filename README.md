# Prueba Técnica QA - OrangeHRM

Automatización del flujo de gestión de empleados en **OrangeHRM** utilizando **Selenium WebDriver** + **Serenity BDD** con el patrón Page Object Model (POM), sobre Java y JUnit.

## 🎯 Flujo automatizado

El escenario de agregar un empleado, validar en directorio que haya quedado registrado ejecuta los siguientes pasos:

1. **Login** con credenciales de administrador en OrangeHRM
2. **Navegación al módulo PIM**
3. **Creación de un nuevo empleado** con nombre, apellido y un código de empleado generado aleatoriamente (evita conflictos por duplicados)
4. **Acceso a la sección de foto de perfil** del empleado creado
5. **Navegación al módulo Directory**
6. **Búsqueda del empleado** mediante el filtro de nombre
7. **Validación** de que la información básica (nombre y apellido) coincide con lo registrado

##Tecnologías usadas

- Java 17
- Selenium WebDriver 4.21.0
- Serenity BDD 4.0.12
- JUnit 4
- Maven

##Cómo ejecutar el proyecto

en la consolta de vs code

mvn clean verify


## Reporte de ejecución

El reporte generado por Serenity BDD (con el detalle de cada paso, capturas de pantalla y resultados) está publicado y disponible para consulta en:

Para VEr el reporte se debe ir a la siguiente URL(https://andresfgal.github.io/Prueba_Tecnica_QALinkTic/)**

En el reporte se puede ver:
- Resumen general de la ejecución (escenario pasado/fallido)
- El detalle paso a paso del escenario, con su respectiva captura de pantalla
- Tiempos de ejecución

## 📁 Estructura del proyecto

```
src/test/java/com/qalinktic/
├── pages/
│   ├── LoginPage.java
│   ├── PimPage.java
│   └── DirectoryPage.java
└── tests/
    └── OrangeHRMTest.java
```
