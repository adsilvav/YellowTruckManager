# YellowTruckManager

## Descripción del proyecto

YellowTruckManager es una aplicación móvil Android desarrollada para apoyar la gestión del mantenimiento preventivo y correctivo de los vehículos de Yellow Truck SpA.

El proyecto busca mejorar la organización de la información relacionada con las mantenciones, permitiendo registrar los trabajos realizados, consultar su historial y administrar productos e insumos utilizados en las actividades de mantenimiento.

La aplicación utiliza una base de datos local, lo que permite almacenar y consultar información sin depender permanentemente de una conexión a Internet.

## Objetivo general

Desarrollar una aplicación móvil Android que permita mejorar la organización, el registro y la consulta de información relacionada con el mantenimiento de vehículos de Yellow Truck SpA, mediante herramientas digitales que faciliten el seguimiento de las actividades realizadas.

## Tecnologías utilizadas

- **Lenguaje de programación:** Kotlin.
- **Entorno de desarrollo:** Android Studio.
- **Interfaz de usuario:** Jetpack Compose.
- **Base de datos local:** Room (SQLite).
- **Control de versiones:** Git y GitHub.
- **Plataforma:** Android.

## Funcionalidades implementadas

La aplicación cuenta con las siguientes funcionalidades:

1. Pantalla de inicio de sesión.
2. Menú principal de navegación.
3. Registro y consulta de productos e insumos.
4. Edición de información de productos.
5. Registro de mantenciones de vehículos.
6. Consulta del historial de mantenciones.
7. Búsqueda de registros mediante la patente del vehículo.
8. Visualización del detalle de las mantenciones.
9. Almacenamiento persistente mediante Room.
10. Consulta de información almacenada sin conexión a Internet.

## Base de datos

YellowTruckManager utiliza Room, una biblioteca de persistencia de Android que trabaja sobre SQLite.

La base de datos permite almacenar información localmente y mantener los registros disponibles después de cerrar y volver a abrir la aplicación.

### Diagrama MER

El proyecto incluye el diagrama Modelo Entidad-Relación (MER) definitivo, que representa gráficamente la estructura de datos y sus relaciones.

![Diagrama MER de YellowTruckManager](MER_YellowTruck.drawio.png)

## Pruebas realizadas

Durante el desarrollo se realizaron pruebas funcionales para verificar el comportamiento de los módulos implementados.

Entre las verificaciones realizadas se encuentran:

- Edición de productos.
- Registro y consulta de mantenciones.
- Búsqueda mediante patente.
- Persistencia de información.
- Funcionamiento sin conexión a Internet.
- Compilación del proyecto en Android Studio.

Los seis casos de prueba revisados obtuvieron resultados satisfactorios.

## Estado del desarrollo

El proyecto cuenta con una versión funcional que incorpora los módulos principales de registro de mantenciones y administración de productos e insumos.

Se ha implementado el almacenamiento local mediante Room y se han realizado pruebas de funcionamiento para verificar el registro, la consulta y la persistencia de información.

El proyecto constituye un prototipo académico funcional y puede continuar ampliándose con nuevas características.

## Trabajo colaborativo

El desarrollo del proyecto fue realizado por el equipo CODEX, integrado por:

- Mariela Maza.
- Cristian Gómez.
- Adrián Silva.

Se utilizó GitHub como herramienta de control de versiones y colaboración, permitiendo organizar y mantener los archivos del proyecto.

## Proyecto académico

YellowTruckManager fue desarrollado en el contexto de la carrera de Ingeniería en Informática, aplicando conocimientos de programación móvil, bases de datos, diseño de interfaces, pruebas de software y control de versiones.

El proyecto busca proponer una solución tecnológica a una necesidad de gestión identificada en Yellow Truck SpA, mediante el desarrollo de una aplicación Android.
