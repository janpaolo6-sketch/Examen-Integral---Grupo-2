import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Actividad4 {

    static class SolicitudCampus {
        int id;
        String solicitante;
        String destino;
        double distanciaMetros;

        public SolicitudCampus(int id, String solicitante, String destino, double distanciaMetros) {
            this.id = id;
            this.solicitante = solicitante;
            this.destino = destino;
            this.distanciaMetros = distanciaMetros;
        }
    }

    // --- ESTRUCTURA FIFO: COLA DE ATENCIÓN DE SOLICITUDES ---
    static class ColaSolicitudes {
        private Queue<SolicitudCampus> cola = new LinkedList<>();

        public void registrarSolicitud(SolicitudCampus solicitud) {
            cola.offer(solicitud);
            System.out.println("[COLA - Encolado] Solicitud #" + solicitud.id + " (" + solicitud.solicitante + " -> " + solicitud.destino + ") en espera.");
        }

        public SolicitudCampus atenderSiguiente() {
            if (cola.isEmpty()) {
                System.out.println("[COLA] No hay solicitudes pendientes en el campus.");
                return null;
            }
            SolicitudCampus atendida = cola.poll();
            System.out.println("[COLA - Atendido] Procesando Solicitud #" + atendida.id + " hacia " + atendida.destino + ".");
            return atendida;
        }
    }

    // --- ESTRUCTURA LIFO: PILA DE HISTORIAL DE ACCIONES (DESHACER) ---
    static class PilaHistorial {
        private Stack<String> pila = new Stack<>();

        public void registrarAccion(String accion) {
            pila.push(accion);
            System.out.println("[PILA - Guardado] Acción registrada: '" + accion + "'");
        }

        public String deshacerUltimaAccion() {
            if (pila.isEmpty()) {
                System.out.println("[PILA] No hay acciones recientes para deshacer.");
                return null;
            }
            String ultima = pila.pop();
            System.out.println("[PILA - Deshacer] Se revirtió: '" + ultima + "'");
            return ultima;
        }
    }

    public static void main(String[] args) {
        ColaSolicitudes colaAtencion = new ColaSolicitudes();
        PilaHistorial historialOperador = new PilaHistorial();

        // 1. Ingresan 3 solicitudes en orden de llegada (FIFO)
        colaAtencion.registrarSolicitud(new SolicitudCampus(101, "Estudiante Ana", "Biblioteca Central", 250.0));
        colaAtencion.registrarSolicitud(new SolicitudCampus(102, "Docente Luis", "Laboratorio de Cómputo", 120.0));
        colaAtencion.registrarSolicitud(new SolicitudCampus(103, "Admin. Carlos", "Pabellón B", 400.0));

        // 2. Se atiende la primera solicitud que llegó (#101)
        SolicitudCampus actual = colaAtencion.atenderSiguiente();
        if (actual != null) {
            historialOperador.registrarAccion("Asignación de Solicitud #" + actual.id + " a Asistente-01");
        }
        historialOperador.registrarAccion("Cambio de ruta hacia Pabellón B para Solicitud #102");

        // 3. El operador revierte la última acción realizada (LIFO)
        historialOperador.deshacerUltimaAccion();
    }
}
