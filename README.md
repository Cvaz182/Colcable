# Proyecto de software COLCABLE

## Aprendiz
Joan Sebastián Alzate Gil

Programa: Análisis y Desarrollo de Software  
Ficha: 3336043

## Descripción del proyecto

Para esta evidencia desarrollé el módulo de gestión de
clientes del proyecto COLCABLE, teniendo en cuenta los
diagramas, diseños y modelos de base de datos realizados
en las evidencias anteriores.

El módulo permite registrar, consultar, actualizar y
eliminar clientes mediante una interfaz web conectada
a una base de datos MySQL utilizando JDBC.

## Herramientas utilizadas

- Java
- Spring Boot
- MySQL Workbench
- JDBC
- Visual Studio Code
- HTML, CSS y JavaScript
- Maven
- Git y GitHub

## Funcionalidades desarrolladas

- Registro de nuevos clientes.
- Consulta y búsqueda de clientes registrados.
- Actualización de la información de los clientes.
- Eliminación de registros.

## Ejecución del proyecto

1. Ejecutar el archivo database/colcable.sql en MySQL Workbench.
2. Abrir el proyecto en Visual Studio Code.
3. Configurar la contraseña de MySQL mediante DB_PASSWORD.
4. Ejecutar el comando mvn spring-boot:run en la terminal.
5. Ingresar desde el navegador a http://localhost:8080/

## Pruebas de funcionamiento

Durante el desarrollo realicé pruebas de conexión a la
base de datos y de las cuatro operaciones CRUD, verificando
su correcto funcionamiento desde Java y la interfaz web.

## Repositorio

https://github.com/Cvaz182/Colcable

## Evidencia AA2-EV02 - Codificación del módulo web con Servlets

Se implementó el módulo de gestión de clientes de COLCABLE
mediante Java Servlets, JSP, HTML y JDBC, conservando los
diseños y la base de datos desarrollados anteriormente.

### Funcionalidades implementadas

- Registro de clientes.
- Consulta de clientes mediante el método GET.
- Registro, actualización y eliminación mediante el método POST.
- Formularios HTML integrados con Servlets.
- Visualización de información mediante JSP y JSTL.
- Conexión a la base de datos MySQL.
- Control de versiones mediante Git y GitHub.

### Ejecución

1. Verificar que MySQL esté funcionando.
2. Configurar la variable de entorno DB_PASSWORD.
3. Ejecutar el comando .\mvnw.cmd spring-boot:run
4. Ingresar a http://localhost:8080/clientes

### Rama de desarrollo

feature/clientes-servlets