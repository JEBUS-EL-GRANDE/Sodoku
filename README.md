# Sudoku - Generador y Solver con Backtracking

**Inteligencia Artificial (INF-418)**

Implementa un generador y resolvedor de Sudoku utilizando **backtracking con heuristicas** de inteligencia artificial.

### Proyecto compilado 
![imagen del proyectos compilados ](readMeIMG/img1.png "imagen del proyecto compilado")

## Estructura del proyecto

```
src/
├── SUDOKU.java        # Lógica principal: generacion y resolucion del tablero
├── Matriz.java        # Representacion de la matriz N×N con validación de reglas
├── Celda.java         # Modelo de una celda (fila, columna, valor)
├── Lista.java         # Lista enlazada simple (estructura de datos auxiliar)
├── Nodo.java          # Nodo para la lista enlazada
├── frmSudoku.java     # Interfaz grafica (GUI) con Swing
└── frmSudoku.form     # Diseño visual del formulario (NetBeans)
```

## Funcionalidades

### Generación de tableros
1. Se genera una solución completa usando backtracking.
2. Se seleccionan aleatoriamente celdas para mantener visibles.
3. Las celdas restantes se vacian para crear el rompecabezas.
4. El nivel de dificultad se calcula automáticamente según el tamaño del tablero.

### Interfaz grafica
La ventana (`frmSudoku`) incluye:
- **Nuevo Juego**: Genera un nuevo tablero aleatorio.
- **Mostrar Solución**: Resuelve el tablero manteniendo los valores ingresados por el usuario.
- **Solucion Directa**: Limpia el tablero y lo resuelve desde cero.
- **Contador de vueltas**: Muestra el numero de iteraciones del algoritmo.

## Compilacion y Ejecución

Abrir el proyecto en NetBeans y presionar **F6**
