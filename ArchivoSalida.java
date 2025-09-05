import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ArchivoSalida {

    public static void guardar(String archivo, String patron, ResultadoBusqueda res, String salida) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(Path.of(salida), StandardCharsets.UTF_8)) {
            bw.write("Archivo: " + archivo + "\n");
            bw.write("Patrón: \"" + patron + "\"\n");
            bw.write("Apariciones: " + res.getPosiciones().size() + "\n");
            bw.write("Comparaciones: " + res.getComparaciones() + "\n");
            bw.write(String.format("Tiempo total: %.3f ms%n", res.getTiempoMs()));
            bw.write("Posiciones (índice base 0):\n");
            for (int pos : res.getPosiciones()) {
                bw.write(Integer.toString(pos));
                bw.newLine();
            }
        }
    }
}