package org.example.actividad7;

import java.util.ArrayList;
import java.util.List;

/**
 * Árbol de decisión binario que se construye a partir de ejemplos.
 * En cada nodo elige la pregunta con mayor ganancia de información (entropía).
 * Cada ejemplo es una fila: respuestas (0 = no, 1 = sí) y, al final, la decisión.
 */
public final class ArbolDecision {

    static class Nodo {
        int pregunta;   // solo se usa en nodos de decisión
        int decision;   // solo se usa en hojas
        Nodo izquierda; // rama NO
        Nodo derecha;   // rama SÍ

        boolean esHoja() {
            return izquierda == null && derecha == null;
        }
    }

    private final String[] preguntas;
    private final String[] decisiones;
    private final Nodo raiz;

    public ArbolDecision(String[] preguntas, String[] decisiones, int[][] ejemplos) {
        if (ejemplos.length == 0) {
            throw new IllegalArgumentException("Se necesita al menos un ejemplo");
        }
        this.preguntas = preguntas;
        this.decisiones = decisiones;
        this.raiz = construir(List.of(ejemplos));
    }

    // ---------- Construcción ----------

    private Nodo construir(List<int[]> ejemplos) {
        Nodo nodo = new Nodo();
        int mejor = mejorPregunta(ejemplos);

        // Caso base: ninguna pregunta aporta información, entonces es una hoja
        if (mejor == -1) {
            nodo.decision = decisionMasFrecuente(ejemplos);
            return nodo;
        }

        // Llamada recursiva: cada rama se construye solo con sus ejemplos
        nodo.pregunta = mejor;
        nodo.izquierda = construir(filtrar(ejemplos, mejor, 0));
        nodo.derecha = construir(filtrar(ejemplos, mejor, 1));
        return nodo;
    }

    private int mejorPregunta(List<int[]> ejemplos) {
        int mejor = -1;
        double mayorGanancia = 0.000001; // margen por redondeo de decimales
        for (int p = 0; p < preguntas.length; p++) {
            double ganancia = ganancia(ejemplos, p);
            if (ganancia > mayorGanancia) {
                mayorGanancia = ganancia;
                mejor = p;
            }
        }
        return mejor;
    }

    // Ganancia = entropía antes de preguntar - entropía promedio después
    double ganancia(List<int[]> ejemplos, int pregunta) {
        List<int[]> no = filtrar(ejemplos, pregunta, 0);
        List<int[]> si = filtrar(ejemplos, pregunta, 1);
        double total = ejemplos.size();
        double despues = no.size() / total * entropia(no) + si.size() / total * entropia(si);
        return entropia(ejemplos) - despues;
    }

    // 0 = todos los ejemplos tienen la misma decisión. Más alto = más mezclados.
    double entropia(List<int[]> ejemplos) {
        double resultado = 0;
        for (int cantidad : contarDecisiones(ejemplos)) {
            if (cantidad > 0) {
                double p = (double) cantidad / ejemplos.size();
                resultado -= p * Math.log(p) / Math.log(2);
            }
        }
        return resultado;
    }

    private int[] contarDecisiones(List<int[]> ejemplos) {
        int[] conteo = new int[decisiones.length];
        for (int[] fila : ejemplos) {
            conteo[fila[preguntas.length]]++; // la última columna es la decisión
        }
        return conteo;
    }

    private int decisionMasFrecuente(List<int[]> ejemplos) {
        int[] conteo = contarDecisiones(ejemplos);
        int mayor = 0;
        for (int i = 1; i < conteo.length; i++) {
            if (conteo[i] > conteo[mayor]) {
                mayor = i;
            }
        }
        return mayor;
    }

    private List<int[]> filtrar(List<int[]> ejemplos, int pregunta, int respuesta) {
        List<int[]> resultado = new ArrayList<>();
        for (int[] fila : ejemplos) {
            if (fila[pregunta] == respuesta) {
                resultado.add(fila);
            }
        }
        return resultado;
    }

    // ---------- Uso: baja desde la raíz hasta una hoja ----------

    public String decidir(int[] respuestas) {
        Nodo actual = raiz;
        while (!actual.esHoja()) {
            actual = respuestas[actual.pregunta] == 1 ? actual.derecha : actual.izquierda;
        }
        return decisiones[actual.decision];
    }

    // Explica por qué se llegó a la decisión
    public String explicar(int[] respuestas) {
        StringBuilder motivo = new StringBuilder();
        Nodo actual = raiz;
        while (!actual.esHoja()) {
            boolean si = respuestas[actual.pregunta] == 1;
            motivo.append(preguntas[actual.pregunta]).append(si ? " SÍ. " : " NO. ");
            actual = si ? actual.derecha : actual.izquierda;
        }
        return motivo.toString().trim();
    }

    // ---------- Operaciones de árbol vistas en clase ----------

    public int contarHojas() {
        return contarHojas(raiz);
    }

    private int contarHojas(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.esHoja()) {
            return 1;
        }
        return contarHojas(nodo.izquierda) + contarHojas(nodo.derecha);
    }

    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo nodo) {
        if (nodo == null) {
            return -1;
        }
        return 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));
    }

    // Recorrido preorden: raíz, izquierda, derecha
    public void mostrar() {
        preOrden(raiz, "", "");
    }

    private void preOrden(Nodo nodo, String sangria, String rama) {
        if (nodo == null) {
            return;
        }
        String texto = nodo.esHoja() ? "=> " + decisiones[nodo.decision] : preguntas[nodo.pregunta];
        System.out.println(sangria + rama + texto);
        preOrden(nodo.izquierda, sangria + "    ", "NO: ");
        preOrden(nodo.derecha, sangria + "    ", "SÍ: ");
    }
}
