# Examen Integral Grupo 2

# Evaluación Integral Final — Sistema Integrador de Algoritmos y Estructuras de Datos

## Integrantes del Equipo

| Integrante                             | Rol / Actividad asignada |
|:---------------------------------------| :--- |
| **Jan Paolo Arellano Bailon**          | Actividad 1 y 8|
| **ALAN LEIBNIZ LLALLIHUAMAN CALDERON** | Actividad 2 y 3 (Estructuras lineales estáticas y dinámicas) |
| **OSCAR MARAVI**                       | Actividad 4 (Estructuras LIFO y FIFO) y Actividad 5 (Recursividad) |
| **Carlos Pérez Scharff**               | Actividad 6 (Grafos y búsqueda) y Actividad 7 (Árbol / Decisión IA básica) |

---

## Planteamiento del problema y modelado inicial, actividad 1.

#### Caso seleccionado
Sistema inteligente de rutas, atención y recomendación para un campus universitario (articulando logística de traslados o entregas internas, gestión de trámites o consultas estudiantiles, recorridos y búsquedas, y toma de decisiones).

#### Contexto, situación y/o problema.

En un campus universitario con múltiples facultades, bibliotecas, laboratorios, cafeterías y puntos de atención, los estudiantes y el personal administrativo realizan desplazamientos diarios, envían solicitudes o pedidos internos y requieren tomar decisiones rápidas (por ejemplo, qué ruta tomar según congestión o distancia, qué aula, espacio o recurso recomendar según disponibilidad y tiempo, o cómo priorizar y auditar acciones en el sistema). Un sistema integrador permite modelar estos flujos mediante estructuras de datos adecuadas para optimizar tiempos de respuesta y uso de memoria.

#### Datos de entrada (o datos iniciales también)
- Catálogo de ubicaciones y nodos del campus: identificador, nombre del edificio o zona, tipo de espacio (facultad, biblioteca, laboratorio, tópico, cafetería) y capacidad o estado.
- Conexiones entre ubicaciones: origen, destino, distancia o tiempo estimado de traslado y nivel de congestión.
- Solicitudes o tareas de usuarios: ID de solicitud, tipo de trámite o pedido, prioridad o urgencia, hora de llegada y estado.
- Parámetros de consulta o recomendación: punto de partida, destino o necesidad del usuario, tiempo disponible y criterios de decisión.

#### Restricciones
- Capacidad máxima definida para arreglos estáticos en módulos de tamaño acotado (control de *overflow* y *underflow*).
- Respeto estricto del orden de llegada (FIFO) en colas de atención y del orden inverso (LIFO) en historiales de acciones o deshacer.
- En algoritmos recursivos, existencia obligatoria de caso base y avance hacia la condición de finalización para evitar `StackOverflowError`.
- Coherencia entre las estructuras lineales (vectores, matrices, listas, pilas, colas) y no lineales (grafos, árboles o reglas de decisión).

#### Procesos principales
1. Registro y consulta de datos base:
Carga y consulta de zonas del campus, métricas tabulares y registros de atención.
2. Gestión dinámica de registros:
Inserción, búsqueda, recorrido o eliminación de elementos cambiantes (por ejemplo, bitácora de incidencias o cola de eventos dinámicos).
3. Control de flujo y retroceso:
Atención ordenada de solicitudes y registro o reversión de acciones recientes.
4. Cálculo recursivo y ordenamiento:
Procesamiento recursivo de estructuras y ordenamiento de registros (por distancia, prioridad o tiempo).
5. Búsqueda de rutas en el grafo:
Exploración o búsqueda de caminos entre puntos del campus (BFS, DFS o A*).
6. Clasificación y toma de decisiones:
Recomendación o decisión apoyada en estructura arbórea o lógica de decisión tipo IA básica.

#### Salida o resolución esperada
- Rutas sugeridas o recorridos entre ubicaciones del campus con su costo, distancia o secuencia de nodos.
- Resultados de búsqueda, ordenamiento y métricas consolidadas (conteos, promedios o resúmenes).
- Estado actualizado de las solicitudes atendidas y del historial de acciones.
- Recomendación o decisión final justificada para el usuario o el operador del sistema.

#### Uso de arreglos y matrices y pertinencia
- Areglos (vectores): pertinentes cuando se trabaja con una colección de tamaño conocido o acotado de elementos homogéneos (por ejemplo, códigos de zonas, tiempos de traslado o puntuaciones de evaluación) con acceso directo por índice en tiempo constante.
- Matrices (arreglos bidimensionales): pertinentes para representar relaciones tabulares o de doble entrada, como una matriz de adyacencia o de tiempos y distancias entre zonas del campus (filas y columnas asociadas a ubicaciones) o una matriz de ocupación o demanda por franja horaria y edificio, facilitando recorridos y consolidaciones rápidas.

---

## Actividad 6: Grafos y búsqueda

**Código:** [`src/main/java/org/example/actividad6`](src/main/java/org/example/actividad6). Ejecutar `Actividad6Grafos`.

#### Representación elegida
El campus es un grafo **no dirigido y ponderado**: cada zona es un vértice y cada camino es una arista con distancia (metros) y congestión (1 baja, 2 media, 3 alta). Los datos son simulados: 8 zonas y 11 caminos.

Se usa una **lista de adyacencia** (un arreglo de listas enlazadas) porque el grafo es disperso: cada zona conecta solo con 2 a 4 vecinas. Ocupa O(V + E), mientras que una matriz de adyacencia ocuparía O(V²) con la mayoría de celdas vacías.

El costo de un camino es `distancia × factor de congestión` (×1, ×1.5 o ×2).

#### Lógica de los algoritmos

| Algoritmo | Cómo funciona | Para qué sirve en el sistema | Tiempo |
| :--- | :--- | :--- | :--- |
| **BFS** | Recorre por niveles con una cola (FIFO) | Ruta con menos tramos | O(V + E) |
| **DFS** | Recursivo: entra hasta el fondo por cada vecino. Caso base: zona visitada o cerrada | Saber qué zonas quedan aisladas si se cierra un edificio | O(V + E) |
| **A\*** | Avanza siempre por la zona con menor `f(n) = g(n) + h(n)` | Ruta de menor costo, considerando la congestión | O(V² + E) |

En A\*, `g(n)` es el costo real desde el origen y `h(n)` es la distancia en línea recta al destino. Esa heurística es **admisible**: ningún camino mide menos que la línea recta y la congestión solo aumenta el costo, así que nunca sobreestima y la ruta obtenida es óptima. La siguiente zona se busca recorriendo un arreglo, suficiente para 8 zonas. Con miles de zonas convendría una cola de prioridad.

#### Utilidad del resultado
De la Puerta Principal al Laboratorio:

| | Ruta | Tramos | Distancia | Costo |
| :--- | :--- | :---: | :---: | :---: |
| BFS | Puerta → Ingeniería → Biblioteca → Laboratorio | 3 | 270 m | 325 |
| A\* | Puerta → Administración → Ingeniería → Biblioteca → Laboratorio | 4 | 300 m | **300** |

BFS da menos tramos, pero pasa por un camino congestionado. A\* camina 30 m más y aun así tarda menos. Por eso el sistema recomienda la ruta de A\*.

---

## Actividad 7: Árbol de decisión (IA básica)

**Código:** [`src/main/java/org/example/actividad7`](src/main/java/org/example/actividad7). Ejecutar `Actividad7Arbol`.

#### Qué decisión produce
Recomienda cómo atender cada solicitud: **ATENCIÓN INMEDIATA**, **IR AHORA**, **ATENCIÓN VIRTUAL** o **PROGRAMAR CITA**. También muestra el motivo, es decir, las preguntas que siguió hasta llegar a la hoja.

#### Cómo funciona
Es un árbol binario. Cada nodo interno es una pregunta (izquierda = NO, derecha = SÍ) y cada hoja es una decisión:

```
¿Es urgente?
    NO: ¿Se puede hacer virtual?
        NO: ¿La ruta es larga?
            NO: ¿Hay mucha cola?
                NO: => IR AHORA
                SÍ: => PROGRAMAR CITA
            SÍ: => PROGRAMAR CITA
        SÍ: ¿La ruta es larga?
            NO: ¿Hay mucha cola?
                NO: => IR AHORA
                SÍ: => ATENCIÓN VIRTUAL
            SÍ: => ATENCIÓN VIRTUAL
    SÍ: => ATENCIÓN INMEDIATA
```

Tiene 7 hojas y altura 4, así que decide con 4 preguntas como máximo.

#### Relación con la IA básica del curso
El árbol no está escrito con `if` anidados: **se construye a partir de 12 casos de ejemplo** (simulados), como un modelo supervisado de clasificación.

1. La **entropía** mide qué tan mezcladas están las decisiones. La inicial es 1.959.
2. Se calcula la **ganancia de información** de cada pregunta: urgente 0.918, virtual 0.500, ruta larga 0.208 y cola 0.208.
3. La de mayor ganancia, "¿Es urgente?", queda como raíz. El proceso se repite recursivamente en cada rama.
4. Caso base: cuando ninguna pregunta aporta información, se crea una hoja.

Hay 16 combinaciones posibles de respuestas y solo 12 ejemplos, por lo que el árbol también clasifica 4 casos que no estaban en la tabla. Su ventaja es que es interpretable. Su límite es que depende de los ejemplos: con casos mal elegidos, decidiría mal.

#### Conexión con el resto del sistema
- **Actividad 6:** A\* calcula la ruta. Si su costo supera 250, la respuesta a "¿La ruta es larga?" es SÍ.
- **Actividad 4:** la cantidad de personas en la cola de atención responde "¿Hay mucha cola?" (más de 5). Por ahora se pasa como número. Al integrar, se usará el tamaño de la cola.

---

## Video de exposición

**Video público de YouTube:** [(https://youtu.be/T3KGgXsYjgM)]

Todos los integrantes deben participar en la exposición con sus cámaras prendidas y explicar el procedimiento, la solución desarrollada y las decisiones tomadas.

---
