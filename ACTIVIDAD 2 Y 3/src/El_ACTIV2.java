public class EI_ACTIV2 {
    // ===== VECTORES (tamaño fijo, estático) =====
    static final int MAX_ZONAS = 6;
    static String[] zonas = new String[MAX_ZONAS];
    static int[] distancias = new int[MAX_ZONAS];
    static int cantidadZonas = 0;

    // ===== MATRIZ DE DISTANCIAS (arreglo bidimensional estático) =====
    static int[][] matrizDistancias = {
            // Aulas, Biblio, Labs, Cafetería, Admin
            {0,   120, 200, 80,  150},
            {120, 0,   90,  60,  100},
            {200, 90,  0,   110, 180},
            {80,  60,  110, 0,   70},
            {150, 100, 180, 70,  0}
    };

    // ===== 1. INSERCIÓN EN VECTOR (con control de tamaño) =====
    static void agregarZona(String nombre, int distancia) {
        if (cantidadZonas >= MAX_ZONAS) {
            System.out.println("Limite de zonas alcanzado (estructura estatica).");
            return;
        }
        zonas[cantidadZonas] = nombre;
        distancias[cantidadZonas] = distancia;
        cantidadZonas++;
    }

    // ===== 2. RECORRIDO DEL VECTOR =====
    static void recorrerZonas() {
        System.out.println("=== ZONAS (vector estatico) ===");
        for (int i = 0; i < cantidadZonas; i++) {
            System.out.println("[" + i + "] " + zonas[i] + " | distancia=" + distancias[i]);
        }
        System.out.println();
    }

    // ===== 3. BÚSQUEDA SECUENCIAL =====
    static int buscarZona(String nombre) {
        for (int i = 0; i < cantidadZonas; i++) {
            if (zonas[i].equalsIgnoreCase(nombre)) return i;
        }
        return -1;
    }

    // ===== 4. MODIFICACIÓN =====
    static void modificarDistancia(String nombre, int nuevaDistancia) {
        int idx = buscarZona(nombre);
        if (idx == -1) {
            System.out.println("Zona no encontrada: " + nombre);
            return;
        }
        distancias[idx] = nuevaDistancia;
        System.out.println("Distancia de " + nombre + " actualizada a " + nuevaDistancia);
    }

    // ===== 5. ELIMINACIÓN SIMULADA EN VECTOR (desplazamiento) =====
    static void eliminarZona(String nombre) {
        int idx = buscarZona(nombre);
        if (idx == -1) {
            System.out.println("Zona no encontrada: " + nombre);
            return;
        }
        for (int i = idx; i < cantidadZonas - 1; i++) {
            zonas[i] = zonas[i + 1];
            distancias[i] = distancias[i + 1];
        }
        zonas[cantidadZonas - 1] = null;
        distancias[cantidadZonas - 1] = 0;
        cantidadZonas--;
        System.out.println("Zona eliminada: " + nombre);
    }

    // ===== 6. ORDENAMIENTO BURBUJA (Semana 3) con conteo de comparaciones =====
    static void ordenarPorDistancia() {
        int comparaciones = 0;
        for (int i = 0; i < cantidadZonas - 1; i++) {
            for (int j = 0; j < cantidadZonas - 1 - i; j++) {
                comparaciones++;
                if (distancias[j] > distancias[j + 1]) {
                    int temp = distancias[j];
                    distancias[j] = distancias[j + 1];
                    distancias[j + 1] = temp;

                    String tempZ = zonas[j];
                    zonas[j] = zonas[j + 1];
                    zonas[j + 1] = tempZ;
                }
            }
        }
        System.out.println("Vector ordenado por distancia. Comparaciones: " + comparaciones);
    }

    // ===== 7. RECORRIDO HORIZONTAL DE MATRIZ (Semana 4) =====
    static void recorrerFilaMatriz(int fila) {
        System.out.println("Distancias desde " + zonas[fila] + ":");
        for (int j = 0; j < cantidadZonas; j++) {
            System.out.print(matrizDistancias[fila][j] + " ");
        }
        System.out.println();
    }

    // ===== 8. OPERACIÓN CON MATRICES: SUMA =====
    static int[][] sumarMatrices(int[][] A, int[][] B) {
        int[][] C = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }

    // ===== 9. OPERACIÓN CON MATRICES: MULTIPLICACIÓN POR ESCALAR =====
    static void multiplicarEscalar(int[][] A, int escalar) {
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                A[i][j] = A[i][j] * escalar;
            }
        }
    }

    // ===== 10. RECOMENDACIÓN: ZONA MÁS CERCANA =====
    static String recomendarMasCercana(int origen) {
        int mejor = -1;
        int menor = Integer.MAX_VALUE;
        for (int j = 0; j < cantidadZonas; j++) {
            if (j != origen && matrizDistancias[origen][j] < menor) {
                menor = matrizDistancias[origen][j];
                mejor = j;
            }
        }
        return mejor == -1 ? "Sin recomendacion"
                : zonas[mejor] + " (distancia " + menor + ")";
    }

    public static void main(String[] args) {
        agregarZona("Aulas", 0);
        agregarZona("Biblioteca", 120);
        agregarZona("Laboratorios", 200);
        agregarZona("Cafeteria", 80);
        agregarZona("Administracion", 150);

        recorrerZonas();

        System.out.println("Indice de Biblioteca: " + buscarZona("Biblioteca"));

        modificarDistancia("Cafeteria", 90);
        recorrerZonas();

        eliminarZona("Administracion");
        recorrerZonas();

        ordenarPorDistancia();
        recorrerZonas();

        recorrerFilaMatriz(0);

        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int[][] C = sumarMatrices(A, B);
        System.out.println("Suma de matrices:");
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[0].length; j++) System.out.print(C[i][j] + " ");
            System.out.println();
        }

        multiplicarEscalar(A, 3);
        System.out.println("A x 3:");
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) System.out.print(A[i][j] + " ");
            System.out.println();
        }

        System.out.println("Zona mas cercana desde Aulas: " + recomendarMasCercana(0));
    }

}
