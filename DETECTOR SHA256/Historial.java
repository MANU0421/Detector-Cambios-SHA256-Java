import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Historial {
    private static final Path ARCHIVO_HISTORIAL = Paths.get("historial.txt");

    // Agrega cada verificacion sin borrar los registros anteriores.
    public static void registrar(String referencia, String archivo,
            String hashOriginal, String hashActual, boolean integro) throws IOException {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        String resultado = integro ? "ARCHIVO INTEGRO" : "CAMBIO DETECTADO";
        String registro = "========================================\n"
                + "Fecha: " + fecha + "\n"
                + "Referencia: " + referencia + "\n"
                + "Archivo: " + archivo + "\n"
                + "SHA-256 original: " + hashOriginal + "\n"
                + "SHA-256 actual: " + hashActual + "\n"
                + "Resultado: " + resultado + "\n\n";
        Files.write(ARCHIVO_HISTORIAL, registro.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static String consultar() throws IOException {
        if (Files.notExists(ARCHIVO_HISTORIAL)) return "Todavia no hay verificaciones registradas.";
        return new String(Files.readAllBytes(ARCHIVO_HISTORIAL), StandardCharsets.UTF_8);
    }
}
