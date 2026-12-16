public class EI_ACTIV3 {
    // ===== NODO (estilo profesor / Semana 5) =====
    static class Nodo {
        int id;
        String estudiante;
        String origen;
        String destino;
        int prioridad; // 1=alta, 2=media, 3=baja
        Nodo next;

        Nodo(int id, String estudiante, String origen, String destino, int prioridad) {
            this.id = id;
            this.estudiante = estudiante;
            this.origen = origen;
            this.destino = destino;
            this.prioridad = prioridad;
            this.next = null;
        }
    }

    // ===== LISTA ENLAZADA SIMPLE =====
    static class ListaSimple {
        Nodo head;

        // Inserción al inicio (solicitud urgente)
        void insertarInicio(Nodo nuevo) {
            nuevo.next = head;
            head = nuevo;
        }

        // Inserción al final (solicitud normal)
        void insertarFinal(Nodo nuevo) {
            if (head == null) { head = nuevo; return; }
            Nodo actual = head;
            while (actual.next != null) actual = actual.next;
            actual.next = nuevo;
        }

        // Inserción en posición intermedia (solicitud programada)
        void insertarEnPosicion(Nodo nuevo, int posicion) {
            if (posicion < 0) throw new IllegalArgumentException("Posicion invalida");
            if (posicion == 0) { insertarInicio(nuevo); return; }
            Nodo actual = head;
            int contador = 0;
            while (actual != null && contador < posicion - 1) {
                actual = actual.next;
                contador++;
            }
            if (actual == null) throw new IllegalArgumentException("Posicion fuera rango");
            nuevo.next = actual.next;
            actual.next = nuevo;
        }

        // Recorrido
        void recorrer() {
            Nodo actual = head;
            while (actual != null) {
                System.out.println("SOLICITUD id=" + actual.id
                        + " | " + actual.estudiante
                        + " | " + actual.origen + "->" + actual.destino
                        + " | prioridad=" + actual.prioridad);
                actual = actual.next;
            }
            System.out.println();
        }

        // Búsqueda por ID (Semana 6)
        Nodo buscarPorId(int id) {
            Nodo actual = head;
            while (actual != null) {
                if (actual.id == id) return actual;
                actual = actual.next;
            }
            return null;
        }

        // Modificación de prioridad (Semana 6)
        void modificarPrioridad(int id, int nuevaPrioridad) {
            Nodo actual = head;
            while (actual != null) {
                if (actual.id == id) {
                    actual.prioridad = nuevaPrioridad;
                    System.out.println("Prioridad de id=" + id + " actualizada a " + nuevaPrioridad);
                    return;
                }
                actual = actual.next;
            }
            System.out.println("Solicitud no encontrada: " + id);
        }

        // Eliminación por valor/ID (Semana 6)
        void eliminarPorId(int id) {
            Nodo actual = head;
            Nodo anterior = null;
            while (actual != null) {
                if (actual.id == id) {
                    if (anterior == null) head = actual.next;
                    else anterior.next = actual.next;
                    System.out.println("Solicitud eliminada: id=" + id);
                    return;
                }
                anterior = actual;
                actual = actual.next;
            }
            System.out.println("Solicitud no encontrada: " + id);
        }

        // Eliminación del último nodo (Semana 6)
        void eliminarUltimo() {
            if (head == null) { System.out.println("Lista vacia"); return; }
            if (head.next == null) { head = null; System.out.println("Se elimino el unico nodo"); return; }
            Nodo actual = head;
            Nodo anterior = null;
            while (actual.next != null) {
                anterior = actual;
                actual = actual.next;
            }
            anterior.next = null;
            System.out.println("Ultimo nodo eliminado: id=" + actual.id);
        }

        // Ordenamiento burbuja sobre la lista (Semana 6)
        void ordenarPorPrioridad() {
            if (head == null) return;
            for (Nodo actual = head; actual != null; actual = actual.next) {
                for (Nodo index = actual.next; index != null; index = index.next) {
                    if (actual.prioridad > index.prioridad) {
                        // intercambiar datos
                        int tempId = actual.id;
                        actual.id = index.id; index.id = tempId;

                        String tempEst = actual.estudiante;
                        actual.estudiante = index.estudiante; index.estudiante = tempEst;

                        String tempOr = actual.origen;
                        actual.origen = index.origen; index.origen = tempOr;

                        String tempDes = actual.destino;
                        actual.destino = index.destino; index.destino = tempDes;

                        int tempPrio = actual.prioridad;
                        actual.prioridad = index.prioridad; index.prioridad = tempPrio;
                    }
                }
            }
        }

        // Regla de decisión / recomendación
        String recomendar(Nodo s) {
            if (s.prioridad == 1)
                return "ATENCION INMEDIATA -> ruta directa " + s.origen + " a " + s.destino;
            else if (s.prioridad == 2)
                return "ATENCION PROGRAMADA -> ruta " + s.origen + " a " + s.destino + " (evitar horas pico)";
            else
                return "ATENCION DIFERIDA -> ruta " + s.origen + " a " + s.destino;
        }
    }

    public static void main(String[] args) {
        ListaSimple solicitudes = new ListaSimple();

        // Inserción al final (normal)
        solicitudes.insertarFinal(new Nodo(101, "Ana", "Aulas", "Biblioteca", 2));
        // Inserción al inicio (urgente)
        solicitudes.insertarInicio(new Nodo(102, "Luis", "Aulas", "Laboratorios", 1));
        // Inserción en posición intermedia (programada)
        solicitudes.insertarEnPosicion(new Nodo(103, "Maria", "Cafeteria", "Biblioteca", 2), 1);
        // Inserción al final
        solicitudes.insertarFinal(new Nodo(104, "Jorge", "Administracion", "Aulas", 3));

        System.out.println("=== SOLICITUDES REGISTRADAS ===");
        solicitudes.recorrer();

        System.out.println("=== BUSQUEDA id=103 ===");
        Nodo encontrada = solicitudes.buscarPorId(103);
        if (encontrada != null)
            System.out.println("Encontrada: " + encontrada.estudiante
                    + " | Decision: " + solicitudes.recomendar(encontrada));

        System.out.println("\n=== MODIFICACION DE PRIORIDAD id=104 -> 1 ===");
        solicitudes.modificarPrioridad(104, 1);

        System.out.println("\n=== ORDENAMIENTO POR PRIORIDAD (burbuja) ===");
        solicitudes.ordenarPorPrioridad();
        solicitudes.recorrer();

        System.out.println("=== ELIMINACION id=103 ===");
        solicitudes.eliminarPorId(103);
        solicitudes.recorrer();

        System.out.println("=== ELIMINACION DEL ULTIMO ===");
        solicitudes.eliminarUltimo();
        solicitudes.recorrer();

        System.out.println("=== RECOMENDACIONES FINALES ===");
        Nodo actual = solicitudes.head;
        while (actual != null) {
            System.out.println(actual.estudiante + ": " + solicitudes.recomendar(actual));
            actual = actual.next;
        }
    }

}
