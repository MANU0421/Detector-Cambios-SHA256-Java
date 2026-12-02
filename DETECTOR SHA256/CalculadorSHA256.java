import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CalculadorSHA256 {
    private static final int TAMANO_BLOQUE = 8192;

    // Lee el archivo por bloques y acumula el resumen SHA-256.
    public static String calcularHash(Path archivo)
            throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream entrada = Files.newInputStream(archivo)) {
            byte[] buffer = new byte[TAMANO_BLOQUE];
            int bytesLeidos;
            while ((bytesLeidos = entrada.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesLeidos);
            }
        }
        // Cada byte se representa con dos caracteres hexadecimales.
        byte[] hash = digest.digest();
        StringBuilder hexadecimal = new StringBuilder(hash.length * 2);
        for (byte b : hash) {
            int valor = b & 0xff;
            hexadecimal.append(Character.forDigit(valor >>> 4, 16));
            hexadecimal.append(Character.forDigit(valor & 0x0f, 16));
        }
        return hexadecimal.toString();
    }
}

