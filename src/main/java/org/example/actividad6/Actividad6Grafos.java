package org.example.actividad6;

/** Actividad 6: el campus como grafo, con BFS, DFS y A*. */
public class Actividad6Grafos {

    public static final int PUERTA = 0;
    public static final int ADMINISTRACION = 1;
    public static final int INGENIERIA = 2;
    public static final int BIBLIOTECA = 3;
    public static final int CAFETERIA = 4;
    public static final int LABORATORIO = 5;
    public static final int TOPICO = 6;
    public static final int AUDITORIO = 7;

    public static void main(String[] args) {
        System.out.println("=== ACTIVIDAD 6: GRAFOS Y BÚSQUEDA ===");
        GrafoCampus campus = crearCampus();

        System.out.println("\n--- LISTA DE ADYACENCIA ---");
        campus.mostrar();

        System.out.println("\n--- BFS: RUTA CON MENOS TRAMOS ---");
        System.out.println(campus.bfs(PUERTA, LABORATORIO));

        System.out.println("\n--- A*: RUTA DE MENOR COSTO ---");
        System.out.println(campus.aEstrella(PUERTA, LABORATORIO));

        System.out.println("\n--- DFS: ZONAS ALCANZABLES DESDE LA PUERTA ---");
        System.out.println("Con todo el campus abierto:");
        mostrarAlcanzables(campus, campus.zonasAlcanzables(PUERTA));
        System.out.println("Con Biblioteca y Cafetería cerradas:");
        mostrarAlcanzables(campus, campus.zonasAlcanzables(PUERTA, BIBLIOTECA, CAFETERIA));
    }

    // Datos simulados del campus. Las zonas se agregan en el orden de las constantes.
    public static GrafoCampus crearCampus() {
        GrafoCampus campus = new GrafoCampus(8);
        campus.agregarZona("Puerta Principal", 0, 0);
        campus.agregarZona("Administración", 60, 0);
        campus.agregarZona("Facultad de Ingeniería", 60, 80);
        campus.agregarZona("Biblioteca", 140, 80);
        campus.agregarZona("Cafetería", 140, 0);
        campus.agregarZona("Laboratorio", 220, 80);
        campus.agregarZona("Tópico", 220, 0);
        campus.agregarZona("Auditorio", 300, 40);

        // origen, destino, metros, congestión (1 baja, 2 media, 3 alta)
        campus.conectar(PUERTA, ADMINISTRACION, 60, 1);
        campus.conectar(PUERTA, INGENIERIA, 110, 2);
        campus.conectar(ADMINISTRACION, INGENIERIA, 80, 1);
        campus.conectar(ADMINISTRACION, CAFETERIA, 80, 3);
        campus.conectar(INGENIERIA, BIBLIOTECA, 80, 1);
        campus.conectar(BIBLIOTECA, CAFETERIA, 80, 2);
        campus.conectar(BIBLIOTECA, LABORATORIO, 80, 1);
        campus.conectar(CAFETERIA, TOPICO, 80, 1);
        campus.conectar(LABORATORIO, TOPICO, 80, 1);
        campus.conectar(LABORATORIO, AUDITORIO, 90, 1);
        campus.conectar(TOPICO, AUDITORIO, 90, 3);
        return campus;
    }

    private static void mostrarAlcanzables(GrafoCampus campus, boolean[] alcanzable) {
        for (int i = 0; i < alcanzable.length; i++) {
            System.out.println("   " + campus.nombre(i) + ": " + (alcanzable[i] ? "sí" : "NO"));
        }
    }
}
