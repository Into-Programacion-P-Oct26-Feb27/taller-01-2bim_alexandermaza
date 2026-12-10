# taller08-2bim
## Integrantes
### Maria Vargas-Alexander Maza

### Problema01 (for)
Genere una solución en lenguaje java que dé como salida lo siguiente.


```
30-60-90-120
29-58-87-116
28-56-84-112
27-54-81-108
26-52-78-104
25-50-75-100
24-48-72-96
23-46-69-92
22-44-66-88
21-42-63-84
20-40-60-80
19-38-57-76
18-36-54-72
17-34-51-68
16-32-48-64
15-30-45-60
14-28-42-56
13-26-39-52
12-24-36-48
11-22-33-44
10-20-30-40
Totales = 420-840-1260-1680
```

### Problema02 (for)

Genere una solución en JAVA que permita presentar un reporte de 20 conversiones de temperatura de Fahrenheit a Celsius. La tabla deberá comenzar con un valor Fahrenheit de 20 grados e incrementarse en valores de 4 grados.
Se recomienda usar la fórmula:

![https://raw.githubusercontent.com/Into-Programacion-P-Oct22-Feb23/taller08/main/imgs/CodeCogsEqn.png](https://raw.githubusercontent.com/Into-Programacion-P-Oct22-Feb23/taller08/main/imgs/CodeCogsEqn.png)

Al final se debe presentar todo en una variable **acumuladora**.

Al final se debe presentar todo en una variable acumuladora.

Así se debe ver la salida
```

Operación(0) Fahrenheit: 20,00 ===> Celcius: -6,67
Operación(1) Fahrenheit: 24,00 ===> Celcius: -4,44
Operación(2) Fahrenheit: 28,00 ===> Celcius: -2,22
Operación(3) Fahrenheit: 32,00 ===> Celcius: 0,00
Operación(4) Fahrenheit: 36,00 ===> Celcius: 2,22
Operación(5) Fahrenheit: 40,00 ===> Celcius: 4,44
Operación(6) Fahrenheit: 44,00 ===> Celcius: 6,67
Operación(7) Fahrenheit: 48,00 ===> Celcius: 8,89
Operación(8) Fahrenheit: 52,00 ===> Celcius: 11,11
Operación(9) Fahrenheit: 56,00 ===> Celcius: 13,33
Operación(10) Fahrenheit: 60,00 ===> Celcius: 15,56
Operación(11) Fahrenheit: 64,00 ===> Celcius: 17,78
Operación(12) Fahrenheit: 68,00 ===> Celcius: 20,00
Operación(13) Fahrenheit: 72,00 ===> Celcius: 22,22
Operación(14) Fahrenheit: 76,00 ===> Celcius: 24,44
Operación(15) Fahrenheit: 80,00 ===> Celcius: 26,67
Operación(16) Fahrenheit: 84,00 ===> Celcius: 28,89
Operación(17) Fahrenheit: 88,00 ===> Celcius: 31,11
Operación(18) Fahrenheit: 92,00 ===> Celcius: 33,33
Operación(19) Fahrenheit: 96,00 ===> Celcius: 35,56
Operación(20) Fahrenheit: 100,00 ===> Celcius: 37,78
```


>Ejercicio tomado de Herrera, A. M. (2015). Diseño y construcción de algoritmos. Ediciones de la U.

### Problema03 (for)
Genere una solución en Java que permita presentar
```
*
**
***
****
*****
*****
****
***
**
*
```

### Problema04 (do-while)


Genere una solución en lenguaje Java que permita simular un sistema de operaciones bancarias.

Inicialmente, se deberá solicitar el nombre del cliente y el saldo inicial de su cuenta bancaria.

El sistema deberá presentar el siguiente menú de opciones:

```text
OPERACIONES BANCARIAS

1. Consultar saldo
2. Depositar dinero
3. Retirar dinero
4. Finalizar operaciones

Seleccione una opción:
```

De acuerdo con la opción seleccionada:

- **Opción 1:** presentar el saldo disponible en la cuenta.
- **Opción 2:** solicitar la cantidad de dinero que desea depositar y actualizar el saldo.
- **Opción 3:** solicitar la cantidad de dinero que desea retirar. La operación deberá realizarse únicamente si existe saldo suficiente.
- **Opción 4:** finalizar el proceso y presentar un reporte de las operaciones realizadas.

El menú deberá presentarse repetidamente hasta que el usuario seleccione la opción 4.

### Consideraciones

- Utilizar la estructura repetitiva `do-while`.
- No permitir depósitos ni retiros con valores menores o iguales a cero.
- No permitir retiros superiores al saldo disponible.
- Contabilizar únicamente los depósitos y retiros realizados exitosamente.
- Utilizar contadores, acumuladores y una cadena de acumulación.
- Presentar los valores monetarios con dos decimales.

### Ejemplo de reporte final

```text
REPORTE DE OPERACIONES BANCARIAS

Cliente: Alexander Torres
Saldo inicial: $100.00

Resumen de operaciones:

Número de consultas de saldo: 2
Número de depósitos: 2
Número de retiros: 2
Total depositado: $150.00
Total retirado: $60.00
Saldo final: $190.00
```

El reporte deberá construirse utilizando una cadena de acumulación y presentarse al finalizar el proceso.
