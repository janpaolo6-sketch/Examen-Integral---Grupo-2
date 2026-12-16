package org.example.actividad6;

/** Resultado de una búsqueda de ruta en el campus. */
public class Ruta {

    private static final double METROS_POR_MINUTO = 80; // velocidad al caminar

    public final String camino;
    public final int tramos;
    public final int distancia;      // metros reales
    public final double costo;       // metros equivalentes (incluye la congestión)
    public final int zonasRevisadas; // cuántas zonas exploró el algoritmo

    Ruta(String camino, int tramos, int distancia, double costo, int zonasRevisadas) {
        this.camino = camino;
        this.tramos = tramos;
        this.distancia = distancia;
        this.costo = costo;
        this.zonasRevisadas = zonasRevisadas;
    }

    public double minutos() {
        return costo / METROS_POR_MINUTO;
    }

    @Override
    public String toString() {
        return camino + String.format("%n   tramos: %d | distancia: %d m | costo: %.0f | tiempo: %.1f min | zonas revisadas: %d",
                tramos, distancia, costo, minutos(), zonasRevisadas);
    }
}
