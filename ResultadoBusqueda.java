import java.util.List;

public class ResultadoBusqueda {
    private List<Integer> posiciones;
    private long comparaciones;
    private double tiempoMs;

    public ResultadoBusqueda(List<Integer> posiciones, long comparaciones, double tiempoMs) {
        this.posiciones = posiciones;
        this.comparaciones = comparaciones;
        this.tiempoMs = tiempoMs;
    }

    public List<Integer> getPosiciones() {
        return posiciones;
    }

    public long getComparaciones() {
        return comparaciones;
    }

    public double getTiempoMs() {
        return tiempoMs;
    }
}