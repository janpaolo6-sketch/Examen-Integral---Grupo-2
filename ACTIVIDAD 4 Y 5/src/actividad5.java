import java.util.ArrayList;
import java.util.List;

public class actividad5 {

    static class SolicitudCampus {
        int id;
        String solicitante;
        String destino;
        double distanciaMetros;
        int tiempoEstimadoMin;

        public SolicitudCampus(int id, String solicitante, String destino, double distanciaMetros, int tiempoEstimadoMin) {
            this.id = id;
            this.solicitante = solicitante;
            this.destino = destino;
            this.distanciaMetros = distanciaMetros;
            this.tiempoEstimadoMin = tiempoEstimadoMin;
        }
    }

    // --- 1. OPERACIÓN RECURSIVA: CÁLCULO DE DISTANCIA TOTAL DE RECORRIDOS ---
    public static double calcularDistanciaTotalRecursiva(List<SolicitudCampus> solicitudes) {
        // CASO BASE
        if (solicitudes.isEmpty()) {
            return 0.0;
        }

        // LLAMADA RECURSIVA
        SolicitudCampus primera = solicitudes.get(0);
        List<SolicitudCampus> resto = solicitudes.subList(1, solicitudes.size());
        return primera.distanciaMetros + calcularDistanciaTotalRecursiva(resto);
    }

    // --- 2. ORDENAMIENTO RECURSIVO: MERGE SORT POR MENOR DISTANCIA EN CAMPUS ---
    public static List<SolicitudCampus> mergeSortSolicitudes(List<SolicitudCampus> solicitudes) {
        // CASO BASE
        if (solicitudes.size() <= 1) {
            return solicitudes;
        }

        int medio = solicitudes.size() / 2;

        // LLAMADAS RECURSIVAS
        List<SolicitudCampus> mitadIzquierda = mergeSortSolicitudes(new ArrayList<>(solicitudes.subList(0, medio)));
        List<SolicitudCampus> mitadDerecha = mergeSortSolicitudes(new ArrayList<>(solicitudes.subList(medio, solicitudes.size())));

        return mezclar(mitadIzquierda, mitadDerecha);
    }

    private static List<SolicitudCampus> mezclar(List<SolicitudCampus> izq, List<SolicitudCampus> der) {
        List<SolicitudCampus> resultado = new ArrayList<>();
        int i = 0, j = 0;

        while (i < izq.size() && j < der.size()) {
            if (izq.get(i).distanciaMetros <= der.get(j).distanciaMetros) {
                resultado.add(izq.get(i));
                i++;
            } else {
                resultado.add(der.get(j));
                j++;
            }
        }

        while (i < izq.size()) {
            resultado.add(izq.get(i));
            i++;
        }

        while (j < der.size()) {
            resultado.add(der.get(j));
            j++;
        }

        return resultado;
    }

    public static void main(String[] args) {
        List<SolicitudCampus> listaDelDia = new ArrayList<>();
        listaDelDia.add(new SolicitudCampus(101, "Estudiante Ana", "Biblioteca Central", 250.0, 4));
        listaDelDia.add(new SolicitudCampus(102, "Docente Luis", "Laboratorio de Cómputo", 120.0, 2));
        listaDelDia.add(new SolicitudCampus(103, "Admin. Carlos", "Pabellón B", 400.0, 6));
        listaDelDia.add(new SolicitudCampus(104, "Alumna Sofía", "Cafetería Principal", 85.0, 1));

        // 1. Ejecutar cálculo recursivo de distancias
        double distanciaTotal = calcularDistanciaTotalRecursiva(listaDelDia);
        System.out.printf("[RECURSIVIDAD] Distancia total acumulada en el campus: %.1f metros%n", distanciaTotal);

        // 2. Ejecutar ordenamiento recursivo (Merge Sort)
        List<SolicitudCampus> ordenadas = mergeSortSolicitudes(listaDelDia);
        System.out.println("\n[MERGE SORT] Solicitudes ordenadas por menor distancia en el campus:");
        for (SolicitudCampus s : ordenadas) {
            System.out.printf(" - Solicitud #%d (%s -> %s): %.1f m | Tiempo est.: %d min%n",
                    s.id, s.solicitante, s.destino, s.distanciaMetros, s.tiempoEstimadoMin);
        }
    }
}
