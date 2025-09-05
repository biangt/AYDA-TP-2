import java.util.ArrayList;
import java.util.List;

public class BusquedaFuerzaBruta {

    public static ResultadoBusqueda buscar(String texto, String patron) {
        int n = texto.length();
        int m = patron.length();
        long comparaciones = 0;
        List<Integer> posiciones = new ArrayList<>();

        long inicio = System.nanoTime();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m) {
                comparaciones++;
                if (texto.charAt(i + j) != patron.charAt(j)) {
                    break;
                }
                j++;
            }
            if (j == m) {
                posiciones.add(i);
            }
        }

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;

        return new ResultadoBusqueda(posiciones, comparaciones, tiempoMs);
    }
}