//Integrantes:
// - Rivarola, Agustin Emanuel (N°9);
// - Torres Gil, Bianca Guadalupe (N°10);

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class App {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1) Archivo fijo (no hace falta pedirlo cada vez)
            String ruta = "resumen_algoritmos.txt";
            String texto;
            try {
                texto = Files.readString(Path.of(ruta), StandardCharsets.UTF_8);
            } catch (NoSuchMethodError e) {
                texto = new String(Files.readAllBytes(Path.of(ruta)), StandardCharsets.UTF_8);
            }

            System.out.println("Archivo cargado: " + ruta);

            // 2) Bucle de búsqueda múltiple
            while (true) {
                System.out.print("\nPatrón a buscar (o 'salir' para terminar): ");
                String patron = sc.nextLine().trim();

                if (patron.equalsIgnoreCase("salir")) {
                    System.out.println("Programa finalizado.");
                    break;
                }

                if (patron.isEmpty()) {
                    System.out.println("El patrón no puede estar vacío.");
                    continue;
                }

                // 3) Ejecutamos la búsqueda
                ResultadoBusqueda res = BusquedaFuerzaBruta.buscar(texto, patron);

                // 4) Mostramos resumen
                System.out.println("\n=== RESULTADOS PARA \"" + patron + "\" ===");
                System.out.println("Apariciones: " + res.getPosiciones().size());
                System.out.println("Comparaciones: " + res.getComparaciones());
                System.out.printf("Tiempo total: %.3f ms%n", res.getTiempoMs());

                // 5) Guardamos salida en archivo distinto para cada palabra
                String salida = "salida_" + patron + ".txt";
                try (BufferedWriter bw = Files.newBufferedWriter(Path.of(salida), StandardCharsets.UTF_8)) {
                    bw.write("Archivo: " + ruta + "\n");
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
                System.out.println("Archivo creado: " + salida);
            }
        } catch (IOException e) {
            System.out.println("Error de E/S: " + e.getMessage());
        }
    }
}
