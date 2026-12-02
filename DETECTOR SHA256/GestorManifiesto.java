import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class GestorManifiesto {
    private static final Path MANIFIESTO = Paths.get("manifiesto.txt");

    // Recupera los identificadores y huellas almacenados.
    private static Properties cargar() throws IOException {
        Properties datos = new Properties();
        if (!Files.notExists(MANIFIESTO)) {
            try (Reader lector = Files.newBufferedReader(MANIFIESTO)) {
                datos.load(lector);
            }
        }
        return datos;
    }

    // Conserva la huella original si la referencia ya existe.
    public static boolean guardarHuella(String identificador, String hash)
            throws IOException {
        Properties datos = cargar();
        if (datos.containsKey(identificador)) return false;
        datos.setProperty(identificador, hash);
        try (Writer escritor = Files.newBufferedWriter(MANIFIESTO)) {
            datos.store(escritor, "Manifiesto SHA-256");
        }
        return true;
    }

    public static String obtenerHuella(String identificador) throws IOException {
        return cargar().getProperty(identificador);
    }

    public static String[] listarReferencias() throws IOException {
        return cargar().stringPropertyNames().stream().sorted().toArray(String[]::new);
    }
}
