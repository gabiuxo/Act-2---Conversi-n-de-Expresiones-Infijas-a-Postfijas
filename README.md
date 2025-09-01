# Conversión de Expresiones Infijas a Postfijas

Este proyecto implementa un algoritmo para convertir expresiones matemáticas de notación infija a notación postfija (también conocida como notación polaca inversa).

## Descripción

El algoritmo utiliza una estructura de datos tipo pila (stack) para gestionar los operadores y asegurar la correcta precedencia y asociación de los mismos.

## Estructura del Proyecto

- `main.java` - Clase principal que contiene el algoritmo de conversión
- `infija.java` - Clase para manejar la expresión de entrada y la implementación de la pila
- `Jerarquia.java` - Clase que maneja las precedencias de los operadores

## Cómo ejecutar

1. Compilar los archivos:
```bash
javac -d .. *.java
```

2. Ejecutar el programa:
```bash
cd ..
java act2.main
```

## Ejemplo de uso

**Entrada:** `2+3*4`
**Salida:** `2 3 4 * +`

**Entrada:** `(2+3)*4`
**Salida:** `2 3 + 4 *`

## Algoritmo

El proceso consiste en:
1. Recorrer la expresión infija carácter por carácter
2. Agregar operandos directamente a la salida
3. Manejar operadores según su precedencia usando una pila
4. Gestionar paréntesis para controlar el orden de operaciones
5. Vaciar la pila al final del proceso
