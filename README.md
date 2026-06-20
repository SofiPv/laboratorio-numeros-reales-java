# Laboratorio de Números Reales en Java

Aplicación de consola desarrollada en Java para practicar conceptos básicos sobre números reales.

El proyecto transforma un cuestionario académico sobre números reales en un laboratorio interactivo. El sistema permite consultar la clasificación de los números reales, clasificar entradas numéricas, convertir fracciones y decimales, trabajar con decimales periódicos, calcular opuestos, resolver valores absolutos, revisar propiedades y contestar un cuestionario.

---

## Objetivo del proyecto

Crear una herramienta didáctica de consola para reforzar temas introductorios de matemáticas mediante programación en Java.

El programa permite practicar:

- Clasificación de números reales.
- Números naturales, enteros, racionales e irracionales.
- Fracciones y decimales.
- Decimales finitos y periódicos.
- Conversión de fracción a decimal.
- Conversión de decimal finito a fracción.
- Conversión de decimal periódico a fracción.
- Opuesto o inverso aditivo.
- Valor absoluto.
- Propiedades básicas.
- Cuestionario interactivo.

---

## Tecnologías utilizadas

- Java
- JDK
- Programación orientada a objetos básica
- BigInteger
- BigDecimal
- Consola / Terminal
- Visual Studio Code

---

## Estructura del repositorio

```text
laboratorio-numeros-reales-java/
├── src/
│   └── LaboratorioNumerosReales.java
├── README.md
└── .gitignore
```

---

## Archivo principal

```text
src/LaboratorioNumerosReales.java
```

Este archivo contiene toda la aplicación.  
El programa está organizado por métodos para separar cada módulo del laboratorio.

---

## Funciones principales

### 1. Clasificación de números reales

Muestra una clasificación textual de los números reales:

- Racionales
- Irracionales
- Naturales
- Enteros
- Fraccionarios
- Decimales finitos
- Decimales periódicos

---

### 2. Clasificador de números

Permite ingresar valores como:

```text
12
-5
0
3/7
-1/2
2.625
pi
e
sqrt(2)
sqrt(9)
```

El sistema indica a qué conjunto pertenece el valor ingresado.

---

### 3. Conversión de fracción a decimal

Convierte fracciones a representación decimal e identifica si el resultado es decimal finito o periódico.

Ejemplo:

```text
3/7 = 0.(428571)
-1/2 = -0.5
```

---

### 4. Conversión de decimal finito a fracción

Convierte decimales finitos a fracción simplificada.

Ejemplo:

```text
2.625 = 21/8
```

---

### 5. Conversión de decimal periódico a fracción

Permite convertir decimales periódicos puros o mixtos usando parte entera, anteperiodo y periodo.

Ejemplo:

```text
1.70(370)
Parte entera: 1
Anteperiodo: 70
Periodo: 370
```

---

### 6. Opuesto e inverso aditivo

Calcula el opuesto de un número.

Ejemplo:

```text
-41 -> 41
12 -> -12
```

---

### 7. Valor absoluto

Calcula la distancia de un número al cero.

Ejemplo:

```text
|-23| = 23
|-1/2| = 1/2
```

---

### 8. Propiedades de la suma

Permite revisar propiedades mediante ejemplos como:

```text
41 + 27 - 27
31(42 + 5)
a + b = b + a
```

---

### 9. Cuestionario interactivo

Incluye preguntas sobre números reales, fracciones, decimales, valor absoluto y propiedades.

Al finalizar muestra:

- Aciertos
- Errores
- Calificación

---

### 10. Exportación de resumen

Genera un archivo llamado:

```text
resumen_numeros_reales.txt
```

El archivo contiene la descripción del proyecto y el historial de acciones realizadas durante la ejecución.

---

## Menú principal

Al ejecutar el programa se muestra el siguiente menú:

```text
=================================================
          LABORATORIO DE NÚMEROS REALES
=================================================
1. Ver clasificación de los números reales
2. Clasificar un número
3. Convertir fracción a decimal
4. Convertir decimal finito a fracción
5. Convertir decimal periódico a fracción
6. Calcular opuesto e inverso aditivo
7. Calcular valor absoluto
8. Practicar propiedades de la suma
9. Resolver cuestionario interactivo
10. Exportar resumen
0. Salir
=================================================
```

---

## Ejecución en Visual Studio Code

Abre la carpeta del proyecto en VSCode.

Desde la terminal integrada, entra a la carpeta `src`:

```bash
cd src
```

Compila el archivo principal:

```bash
javac LaboratorioNumerosReales.java
```

Ejecuta el programa:

```bash
java LaboratorioNumerosReales
```

---

## Ejecución desde terminal

Desde la raíz del proyecto:

```bash
cd src
javac LaboratorioNumerosReales.java
java LaboratorioNumerosReales
```

---

## Ejemplos de uso

### Fracción a decimal

Entrada:

```text
3/7
```

Salida:

```text
Fracción simplificada: 3/7
Representación decimal: 0.(428571)
Tipo: decimal periódico.
```

---

### Decimal finito a fracción

Entrada:

```text
2.625
```

Salida:

```text
Fracción equivalente: 21/8
```

---

### Valor absoluto

Entrada:

```text
-23
```

Salida:

```text
|-23| = 23
```

---

## Enfoque académico

Este proyecto toma como base un cuestionario de matemáticas sobre números reales y lo convierte en una aplicación funcional de consola.

El objetivo es que el usuario pueda practicar los temas de forma interactiva en lugar de sólo leer respuestas escritas.

---

## Autora

**Sofía Pacheco**  
GitHub: [SofiPv](https://github.com/SofiPv)

---

## Licencia

Este proyecto se distribuye bajo licencia MIT.
