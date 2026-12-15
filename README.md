# Examen Integral Grupo 2

# Evaluación Integral Final — Sistema Integrador de Algoritmos y Estructuras de Datos

## Integrantes del Equipo

| Integrante | Rol / Actividad asignada |
| :--- | :--- |
| **Jan Paolo Arellano Bailon** | Actividad 1 y 8|
| **ALAN LEIBNIZ LLALLIHUAMAN CALDERON** | Actividad 2 y 3 (Estructuras lineales estáticas y dinámicas) |
| **OSCAR MARAVI** | Actividad 4 (Estructuras LIFO y FIFO) y Actividad 5 (Recursividad) |
| **[Integrante 4]** | Actividad 6 (Grafos y búsqueda) y Actividad 7 (Árbol / Decisión IA básica) |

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

## Video de exposición

**Video público de YouTube:** [Link del video]

Todos los integrantes deben participar en la exposición con sus cámaras prendidas y explicar el procedimiento, la solución desarrollada y las decisiones tomadas.

---
