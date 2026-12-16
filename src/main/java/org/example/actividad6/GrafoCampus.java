package org.example.actividad6;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * Grafo no dirigido y ponderado del campus.
 * Vértices = zonas. Aristas = caminos entre zonas.
 * Representación: lista de adyacencia (un arreglo de listas enlazadas).
 */
public class GrafoCampus {

    // Nodo de la lista enlazada de vecinos: un camino que sale de una zona
    static class Arista {
        int destino;
        int distancia;   // metros
        int congestion;  // 1 = baja, 2 = media, 3 = alta
        Arista siguiente;

        Arista(int destino, int distancia, int congestion, Arista siguiente) {
            this.destino = destino;
            this.distancia = distancia;
            this.congestion = congestion;
            this.siguiente = siguiente;
        }

        // Costo en "metros equivalentes": la congestión encarece el tramo (x1, x1.5 o x2)
        double costo() {
            return distancia * (1 + (congestion - 1) * 0.5);
        }
    }

    private final String[] zonas;
    private final int[] x; // coordenadas en metros, las usa la heurística de A*
    private final int[] y;
    private final Arista[] adyacencia; // adyacencia[i] = primer vecino de la zona i
    private int usados = 0;

    public GrafoCampus(int capacidad) {
        zonas = new String[capacidad];
        x = new int[capacidad];
        y = new int[capacidad];
        adyacencia = new Arista[capacidad];
    }

    // ---------- Construcción del grafo ----------

    public void agregarZona(String nombre, int coordX, int coordY) {
        if (usados == zonas.length) {
            throw new IllegalStateException("Overflow: no hay espacio para más zonas");
        }
        zonas[usados] = nombre;
        x[usados] = coordX;
        y[usados] = coordY;
        usados++;
    }

    // Grafo no dirigido: el camino se registra en ambos sentidos
    public void conectar(int a, int b, int distancia, int congestion) {
        validar(a);
        validar(b);
        if (congestion < 1 || congestion > 3) {
            throw new IllegalArgumentException("La congestión debe ser 1, 2 o 3");
        }
        // Un camino real nunca mide menos que la línea recta. Si lo permitiéramos,
        // la heurística podría sobreestimar y A* dejaría de ser óptimo.
        if (distancia < lineaRecta(a, b)) {
            throw new IllegalArgumentException("Distancia menor que la línea recta");
        }
        adyacencia[a] = new Arista(b, distancia, congestion, adyacencia[a]);
        adyacencia[b] = new Arista(a, distancia, congestion, adyacencia[b]);
    }

    // ---------- BFS: ruta con menos tramos ----------

    public Ruta bfs(int origen, int destino) {
        validar(origen);
        validar(destino);
        boolean[] visitado = new boolean[usados];
        int[] padre = new int[usados]; // desde qué zona llegamos a cada una
        Arrays.fill(padre, -1);
        int revisadas = 0;

        Queue<Integer> cola = new ArrayDeque<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll(); // FIFO: primero las zonas más cercanas en tramos
            revisadas++;
            if (actual == destino) {
                return armarRuta(destino, padre, revisadas);
            }
            for (Arista a = adyacencia[actual]; a != null; a = a.siguiente) {
                if (!visitado[a.destino]) {
                    visitado[a.destino] = true;
                    padre[a.destino] = actual;
                    cola.add(a.destino);
                }
            }
        }
        return null; // no existe camino
    }

    // ---------- DFS: zonas alcanzables ----------

    // Devuelve true en cada zona a la que se puede llegar sin pasar por las cerradas
    public boolean[] zonasAlcanzables(int origen, int... cerradas) {
        validar(origen);
        boolean[] cerrada = new boolean[usados];
        for (int c : cerradas) {
            validar(c);
            cerrada[c] = true;
        }
        boolean[] visitado = new boolean[usados];
        dfs(origen, visitado, cerrada);
        return visitado;
    }

    private void dfs(int actual, boolean[] visitado, boolean[] cerrada) {
        // Caso base: zona ya visitada o cerrada
        if (visitado[actual] || cerrada[actual]) {
            return;
        }
        visitado[actual] = true;
        // Llamada recursiva: entra hasta el fondo por cada vecino
        for (Arista a = adyacencia[actual]; a != null; a = a.siguiente) {
            dfs(a.destino, visitado, cerrada);
        }
    }

    // ---------- A*: ruta de menor costo ----------

    public Ruta aEstrella(int origen, int destino) {
        validar(origen);
        validar(destino);
        double[] g = new double[usados]; // costo real desde el origen
        int[] padre = new int[usados];
        boolean[] cerrado = new boolean[usados];
        Arrays.fill(g, Double.POSITIVE_INFINITY);
        Arrays.fill(padre, -1);
        g[origen] = 0;
        int revisadas = 0;

        while (true) {
            int actual = menorF(g, cerrado, destino);
            if (actual == -1) {
                return null; // ya no quedan zonas por explorar: no existe camino
            }
            revisadas++;
            if (actual == destino) {
                return armarRuta(destino, padre, revisadas);
            }
            cerrado[actual] = true;

            for (Arista a = adyacencia[actual]; a != null; a = a.siguiente) {
                double nuevoCosto = g[actual] + a.costo();
                if (nuevoCosto < g[a.destino]) { // encontramos un camino mejor
                    g[a.destino] = nuevoCosto;
                    padre[a.destino] = actual;
                }
            }
        }
    }

    // Elige la zona pendiente con menor f(n) = g(n) + h(n)
    private int menorF(double[] g, boolean[] cerrado, int destino) {
        int mejor = -1;
        double mejorF = Double.POSITIVE_INFINITY;
        for (int i = 0; i < usados; i++) {
            double f = g[i] + lineaRecta(i, destino);
            if (!cerrado[i] && f < mejorF) {
                mejorF = f;
                mejor = i;
            }
        }
        return mejor;
    }

    // Heurística h(n): distancia en línea recta
    private double lineaRecta(int a, int b) {
        return Math.hypot(x[a] - x[b], y[a] - y[b]);
    }

    // ---------- Apoyo ----------

    // Retrocede por los padres desde el destino y suma distancia y costo
    private Ruta armarRuta(int destino, int[] padre, int revisadas) {
        String camino = zonas[destino];
        int tramos = 0;
        int distancia = 0;
        double costo = 0;
        for (int i = destino; padre[i] != -1; i = padre[i]) {
            Arista a = buscarArista(padre[i], i);
            camino = zonas[padre[i]] + " -> " + camino;
            tramos++;
            distancia += a.distancia;
            costo += a.costo();
        }
        return new Ruta(camino, tramos, distancia, costo, revisadas);
    }

    private Arista buscarArista(int origen, int destino) {
        Arista mejor = null;
        for (Arista a = adyacencia[origen]; a != null; a = a.siguiente) {
            if (a.destino == destino && (mejor == null || a.costo() < mejor.costo())) {
                mejor = a;
            }
        }
        return mejor;
    }

    private void validar(int zona) {
        if (zona < 0 || zona >= usados) {
            throw new IllegalArgumentException("Zona inexistente: " + zona);
        }
    }

    public int cantidadZonas() {
        return usados;
    }

    public String nombre(int zona) {
        validar(zona);
        return zonas[zona];
    }

    public void mostrar() {
        for (int i = 0; i < usados; i++) {
            System.out.print(i + ". " + zonas[i] + ": ");
            for (Arista a = adyacencia[i]; a != null; a = a.siguiente) {
                System.out.print("[" + zonas[a.destino] + ", " + a.distancia
                        + " m, congestión " + a.congestion + "] ");
            }
            System.out.println();
        }
    }
}
