# Ejercicio 2 – Calculating Function (Codeforces 486A)

Este repositorio contiene dos soluciones al problema [486A - Calculating Function](https://codeforces.com/problemset/problem/486/A) de la plataforma Codeforces.

## 🧠 Enunciado Resumido

Dado un número entero positivo `n`, se define la función:

`f(n) = -1 + 2 - 3 + 4 - 5 + ... + (-1)^n * n`

El objetivo es calcular el valor de `f(n)`.

**Entrada:**
- Un número entero `n` (1 ≤ n ≤ 10¹⁵)

**Salida:**
- El valor de la función `f(n)`.

## 🚀 Soluciones Implementadas

### ✅ Solución Cándida

- **Enfoque:** Suma iterativa alternando signos.
- **Complejidad:** O(n)
- **Ventaja:** Fácil de implementar y entender.
- **Desventaja:** Ineficiente para valores grandes de `n` debido a su complejidad lineal.

### ⚡ Solución Óptima

- **Enfoque:** Análisis matemático basado en la paridad del número.
- **Complejidad:** O(1)
- **Ventaja:** Muy eficiente incluso para `n` grandes (hasta 10¹⁵).
- **Desventaja:** Requiere razonamiento matemático previo para deducir la fórmula.

## 🧪 Ejemplo de Entrada
4

## ➡️Salida esperada
2


## ⚙️ Tecnologías utilizadas

- *Apache NetBeans IDE*: 21  ![NetBeans](https://img.shields.io/badge/Apache_NetBeans-21-orange.svg)
- *Java Development Kit (JDK)*: 19  ![Java](https://img.shields.io/badge/Java-19-blue.svg)
- *Lenguaje*: Java
