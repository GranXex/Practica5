# Práctica 5 - Sistema de Mazo de Cartas en Java

Este proyecto implementa un sistema básico orientado a objetos para gestionar un juego de cartas, desarrollado en Java. 

## Estructura de Clases
* **Carta:** Representa una carta individual con `valor` y `tipo`.
* **Mazo:** Gestiona una colección de 52 cartas. Permite barajar, repartir, agregar y quitar cartas (gestión de pila).
* **Jugador:** Entidad que recibe cartas, se deshace de ellas y cuyo `nombre` es de acceso público.
* **Juego:** Contiene el método `main()` que demuestra el flujo completo del programa.

## Requerimientos
* Java JDK 17 o superior.
* IDE (Visual Studio Code recomendado).

## Cómo compilar y ejecutar en terminal (Mac/Linux)
1. Abrir la terminal y navegar a la carpeta del proyecto.
2. Compilar los archivos: `javac *.java`
3. Ejecutar el programa: `java Juego`

## Pruebas Unitarias
El proyecto incluye un conjunto de pruebas (`PruebasSuiteTest.java`) utilizando JUnit 5 para asegurar el correcto funcionamiento del mazo y el flujo de los jugadores.

## Documentación
El código fuente está documentado siguiendo el estándar `Javadoc`. Para generar la documentación HTML, ejecuta:
`javadoc -d docs *.java`