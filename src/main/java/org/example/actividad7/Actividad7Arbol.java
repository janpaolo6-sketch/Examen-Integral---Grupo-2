package org.example.actividad7;

import org.example.actividad6.Actividad6Grafos;
import org.example.actividad6.GrafoCampus;
import org.example.actividad6.Ruta;

import java.util.List;

/** Actividad 7: recomienda cómo atender una solicitud usando la ruta de la Actividad 6. */
public class Actividad7Arbol {

    private static final double RUTA_LARGA = 250; // metros equivalentes, unos 3 minutos
    private static final int COLA_LARGA = 5;      // personas esperando

    static final String[] PREGUNTAS = {
            "¿Es urgente?",
            "¿Se puede hacer virtual?",
            "¿La ruta es larga?",
            "¿Hay mucha cola?"
    };

    static final String[] DECISIONES = {
            "ATENCIÓN INMEDIATA",
            "IR AHORA",
            "ATENCIÓN VIRTUAL",
            "PROGRAMAR CITA"
    };

    // Casos simulados. Columnas: urgente, virtual, ruta larga, mucha cola, decisión
    static final int[][] EJEMPLOS = {
            {1, 0, 0, 0, 0},
            {1, 0, 1, 1, 0},
            {1, 1, 0, 1, 0},
            {1, 1, 1, 0, 0},
            {0, 0, 0, 0, 1},
            {0, 1, 0, 0, 1},
            {0, 1, 1, 0, 2},
            {0, 1, 0, 1, 2},
            {0, 1, 1, 1, 2},
            {0, 0, 1, 0, 3},
            {0, 0, 0, 1, 3},
            {0, 0, 1, 1, 3}
    };

    public static void main(String[] args) {
        System.out.println("=== ACTIVIDAD 7: ÁRBOL DE DECISIÓN ===");
        GrafoCampus campus = Actividad6Grafos.crearCampus();
        ArbolDecision arbol = crearArbol();

        System.out.println("\n--- GANANCIA DE CADA PREGUNTA EN LA RAÍZ ---");
        List<int[]> ejemplos = List.of(EJEMPLOS);
        System.out.printf("Entropía inicial: %.3f%n", arbol.entropia(ejemplos));
        for (int p = 0; p < PREGUNTAS.length; p++) {
            System.out.printf("%s ganancia = %.3f%n", PREGUNTAS[p], arbol.ganancia(ejemplos, p));
        }

        System.out.println("\n--- ÁRBOL CONSTRUIDO (PREORDEN) ---");
        arbol.mostrar();
        System.out.println("Hojas: " + arbol.contarHojas() + " | Altura: " + arbol.altura());

        System.out.println("\n--- RECOMENDACIONES ---");
        atender(campus, arbol, "Malestar de salud", Actividad6Grafos.PUERTA, Actividad6Grafos.TOPICO, true, false, 8);
        atender(campus, arbol, "Constancia de estudios", Actividad6Grafos.AUDITORIO, Actividad6Grafos.ADMINISTRACION, false, true, 2);
        atender(campus, arbol, "Préstamo de libro", Actividad6Grafos.INGENIERIA, Actividad6Grafos.BIBLIOTECA, false, false, 1);
        atender(campus, arbol, "Firma de documento", Actividad6Grafos.PUERTA, Actividad6Grafos.ADMINISTRACION, false, false, 9);
    }

    public static ArbolDecision crearArbol() {
        return new ArbolDecision(PREGUNTAS, DECISIONES, EJEMPLOS);
    }

    // Une ambas actividades: A* calcula la ruta y el árbol decide
    public static String atender(GrafoCampus campus, ArbolDecision arbol, String tramite,
                                 int origen, int destino, boolean urgente, boolean virtual, int personasEnCola) {
        Ruta ruta = campus.aEstrella(origen, destino);
        // Si no hay camino, la zona se trata como lejana
        boolean rutaLarga = ruta == null || ruta.costo > RUTA_LARGA;

        int[] respuestas = {
                urgente ? 1 : 0,
                virtual ? 1 : 0,
                rutaLarga ? 1 : 0,
                personasEnCola > COLA_LARGA ? 1 : 0
        };
        String decision = arbol.decidir(respuestas);

        System.out.println("\nSolicitud: " + tramite + " (personas en cola: " + personasEnCola + ")");
        System.out.println("Ruta: " + (ruta == null ? "sin camino disponible" : ruta));
        System.out.println("Decisión: " + decision);
        System.out.println("Motivo: " + arbol.explicar(respuestas));
        return decision;
    }
}
