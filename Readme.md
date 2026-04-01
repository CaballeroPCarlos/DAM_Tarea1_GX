# Aplicación de Control de Notas

## 1. Presentación

La aplicación desarrollada permite registrar alumnos ingresando su apellido, curso y tres notas. A partir de estos datos, el sistema calcula automáticamente el promedio y determina si el alumno está aprobado o desaprobado.

Su propósito es aplicar conceptos básicos de programación en Android, especialmente el uso de estructuras condicionales.

---

## 2. Funciones principales

### Registro de datos

Permite ingresar:

* Apellido
* Curso
* Tres notas

Se valida que los campos no estén vacíos y que las notas estén en el rango de 0 a 20.

### Cálculo del promedio

El sistema calcula el promedio de las tres notas ingresadas mediante una operación aritmética simple.

### Evaluación del estado

Se determina si el alumno está aprobado o desaprobado en función de su promedio.

### Visualización

Los resultados se muestran en una lista donde se visualiza:

* Apellido
* Curso
* Promedio
* Estado

---

## 3. Uso de la sentencia condicional

La sentencia condicional permite tomar decisiones dentro del programa según se cumpla o no una condición.

En esta aplicación, se utiliza para evaluar el promedio del alumno:

* Si el promedio es mayor o igual a 11, el alumno está aprobado.
* Si el promedio es menor a 11, el alumno está desaprobado.

Esto se implementa mediante una estructura condicional, permitiendo que el sistema determine automáticamente el estado del alumno en base a sus notas.

---
