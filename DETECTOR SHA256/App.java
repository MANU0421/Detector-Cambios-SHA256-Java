import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.AccessDeniedException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

public class App {
    private static final Color FONDO = new Color(16, 24, 39);
    private static final Color PANEL = new Color(30, 41, 59);
    private static final Color TEXTO = new Color(241, 245, 249);
    private static final Color SECUNDARIO = new Color(186, 201, 220);
    private static JFrame ventana;
    private static JPanel botones;
    private static JLabel estado;
    private static JProgressBar progreso;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::mostrarMenu);
    }

    // Ventana principal y menú de seis opciones.
    public static void mostrarMenu() {
        ventana = new JFrame("Detector SHA-256 | Proyecto 3");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel principal = new JPanel(new BorderLayout(0, 18));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(24, 24, 20, 24));
        ventana.setContentPane(principal);

        JPanel encabezado = new JPanel();
        encabezado.setOpaque(false);
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        JLabel titulo = etiqueta("Detector SHA-256", 30, TEXTO);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD));
        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(6));
        encabezado.add(etiqueta("Sistema de verificación de integridad de archivos", 15, SECUNDARIO));
        principal.add(encabezado, BorderLayout.NORTH);

        botones = new JPanel(new GridLayout(3, 2, 12, 12));
        botones.setOpaque(false);
        agregarBoton("Generar huella", "Registrar un archivo", new Color(147, 197, 253), App::generarHuella);
        agregarBoton("Verificar archivo", "Comparar con una referencia", new Color(134, 239, 172), App::verificarArchivo);
        agregarBoton("Ver manifiesto", "Consultar huellas originales", new Color(147, 197, 253), App::mostrarManifiesto);
        agregarBoton("Ver historial", "Consultar verificaciones", new Color(196, 181, 253), App::mostrarHistorial);
        agregarBoton("Información", "Criptografía y seguridad", new Color(253, 224, 71), App::mostrarInformacion);
        agregarBoton("Salir", "Cerrar el programa", new Color(252, 165, 165), () -> ventana.dispose());
        principal.add(botones, BorderLayout.CENTER);

        JPanel pie = new JPanel();
        pie.setOpaque(false);
        pie.setLayout(new BoxLayout(pie, BoxLayout.Y_AXIS));
        JLabel aviso = etiqueta("<html>Advertencia: la integridad depende de un manifiesto confiable. "
                + "Un hash por sí solo no demuestra autenticidad.</html>", 13, new Color(253, 224, 71));
        pie.add(aviso);
        pie.add(Box.createVerticalStrut(12));
        estado = etiqueta("Listo para trabajar  |  Proyecto 3 · Versión 1.0", 13, SECUNDARIO);
        pie.add(estado);
        progreso = new JProgressBar();
        progreso.setIndeterminate(false);
        progreso.setVisible(false);
        pie.add(progreso);
        principal.add(pie, BorderLayout.SOUTH);
        ventana.setMinimumSize(new Dimension(640, 450));
        ventana.setSize(780, 520);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    private static JLabel etiqueta(String texto, int tamano, Color color) {
        JLabel label = new JLabel(texto);
        label.setForeground(color);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, tamano));
        return label;
    }

    private static void agregarBoton(String titulo, String descripcion, Color color, Runnable accion) {
        JButton boton = new JButton("<html><center><b>" + titulo
                + "</b><br><small>" + descripcion + "</small></center></html>");
        boton.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
        boton.setForeground(color);
        boton.setBackground(PANEL);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(65, 81, 105)));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.addActionListener(e -> accion.run());
        botones.add(boton);
    }

    // Ejecuta operaciones de archivos fuera del hilo de la interfaz.
    private static <T> void trabajar(String mensaje, Callable<T> tarea, Consumer<T> alTerminar) {
        for (Component boton : botones.getComponents()) boton.setEnabled(false);
        ventana.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        estado.setText(mensaje);
        progreso.setVisible(true);
        progreso.setIndeterminate(true);
        new SwingWorker<T, Void>() {
            @Override protected T doInBackground() throws Exception { return tarea.call(); }
            @Override protected void done() {
                try {
                    T resultado = get();
                    alTerminar.accept(resultado);
                } catch (ExecutionException e) {
                    mostrarError(e.getCause());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    mostrarError(e);
                } catch (RuntimeException e) {
                    mostrarError(e);
                } finally {
                    progreso.setIndeterminate(false);
                    progreso.setVisible(false);
                    estado.setText("Listo para trabajar  |  Proyecto 3 · Versión 1.0");
                    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    for (Component boton : botones.getComponents()) boton.setEnabled(true);
                }
            }
        }.execute();
    }

    public static File seleccionarArchivo() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccionar archivo local");
        selector.setFileSelectionMode(JFileChooser.FILES_ONLY);
        if (selector.showOpenDialog(ventana) != JFileChooser.APPROVE_OPTION) return null;
        File archivo = selector.getSelectedFile();
        if (archivo == null || !Files.isRegularFile(archivo.toPath()) || !Files.isReadable(archivo.toPath())) {
            JOptionPane.showMessageDialog(ventana,
                    "El archivo seleccionado no existe o no se puede leer.\nComprueba su ubicación y vuelve a intentarlo.",
                    "Archivo no disponible", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return archivo;
    }

    public static void generarHuella() {
        File archivo = seleccionarArchivo();
        if (archivo == null) return;
        String entrada = JOptionPane.showInputDialog(ventana,
                "Escribe un identificador para el archivo:", archivo.getName());
        if (entrada == null) return;
        final String referencia = entrada.trim();
        if (referencia.isEmpty() || referencia.contains("\n") || referencia.contains("\r")) {
            JOptionPane.showMessageDialog(ventana, "Escribe un identificador válido.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        trabajar("Calculando SHA-256 y guardando la referencia...", () -> {
            long tamano = Files.size(archivo.toPath());
            String hash = CalculadorSHA256.calcularHash(archivo.toPath());
            boolean guardado = GestorManifiesto.guardarHuella(referencia, hash);
            return new Generacion(hash, tamano, guardado);
        }, resultado -> {
            if (!resultado.guardado()) {
                JOptionPane.showMessageDialog(ventana, "El identificador ya existe.\nSe conserva la huella original. Utiliza otro identificador.",
                        "Referencia duplicada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            mostrarResultado("Generación de huella", "HUELLA GENERADA CORRECTAMENTE", true,
                    "Referencia: " + referencia + "\nArchivo: " + archivo.getName()
                    + "\nTamaño: " + resultado.tamano() + " bytes\n\nSHA-256:\n" + resultado.hash()
                    + "\n\nLongitud: " + resultado.hash().length() + " caracteres\nHuella guardada en el manifiesto.");
        });
    }

    public static void verificarArchivo() {
        try {
            String[] referencias = GestorManifiesto.listarReferencias();
            if (referencias.length == 0) {
                JOptionPane.showMessageDialog(ventana, "No hay huellas registradas. Primero genera una huella.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String referencia = (String) JOptionPane.showInputDialog(ventana, "Selecciona la referencia original:",
                    "Verificar archivo", JOptionPane.QUESTION_MESSAGE, null, referencias, referencias[0]);
            if (referencia == null) return;
            File archivo = seleccionarArchivo();
            if (archivo == null) return;
            trabajar("Verificando integridad del archivo...", () -> {
                String original = GestorManifiesto.obtenerHuella(referencia);
                if (original == null || !original.matches("[0-9a-fA-F]{64}"))
                    throw new IllegalStateException("La huella original no es válida.");
                long tamano = Files.size(archivo.toPath());
                String actual = CalculadorSHA256.calcularHash(archivo.toPath());
                boolean integro = original.equalsIgnoreCase(actual);
                String aviso = "";
                try {
                    Historial.registrar(referencia, archivo.getName(), original, actual, integro);
                } catch (IOException e) {
                    aviso = "\n\nAdvertencia: no se pudo guardar el historial. " + e.getMessage();
                }
                return new Verificacion(original, actual, tamano, integro, aviso);
            }, r -> mostrarResultado("Resultado de verificación", r.integro() ? "ARCHIVO ÍNTEGRO" : "CAMBIO DETECTADO", r.integro(),
                    (r.integro() ? "No se detectaron cambios." : "El contenido no coincide con la referencia original.")
                    + "\n\nReferencia: " + referencia + "\nArchivo: " + archivo.getName()
                    + "\nTamaño: " + r.tamano() + " bytes\n\nSHA-256 original:\n" + r.original()
                    + "\n\nSHA-256 actual:\n" + r.actual() + r.aviso()));
        } catch (Exception e) { mostrarError(e); }
    }

    public static void mostrarManifiesto() {
        trabajar("Consultando manifiesto...", () -> {
            String[] referencias = GestorManifiesto.listarReferencias();
            StringBuilder contenido = new StringBuilder("MANIFIESTO DE HUELLAS DIGITALES\n\nTotal de referencias: "
                    + referencias.length + "\n\n");
            for (String referencia : referencias) {
                contenido.append("Referencia: ").append(referencia).append("\nSHA-256: ")
                        .append(GestorManifiesto.obtenerHuella(referencia)).append("\n\n");
            }
            return contenido.toString();
        }, texto -> mostrarContenido("Manifiesto de huellas digitales", texto));
    }

    public static void mostrarHistorial() {
        trabajar("Consultando historial...", Historial::consultar,
                texto -> mostrarContenido("Historial de verificaciones", texto));
    }

    private static JScrollPane areaTexto(String contenido, int filas) {
        JTextArea area = new JTextArea(contenido, filas, 65);
        area.setEditable(false);
        area.setFont(new Font("Dialog", Font.PLAIN, 16));
        area.setForeground(Color.BLACK);
        area.setBackground(Color.WHITE);
        area.setMargin(new Insets(10, 10, 10, 10));
        area.setLineWrap(true);
        area.setWrapStyleWord(false);
        area.setCaretPosition(0);
        JScrollPane scroll = new JScrollPane(area);
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        scroll.setPreferredSize(new Dimension(Math.min(850, pantalla.width - 100),
                Math.min(filas == 20 ? 480 : 320, pantalla.height - 180)));
        return scroll;
    }

    public static void mostrarContenido(String titulo, String contenido) {
        JOptionPane.showMessageDialog(ventana, areaTexto(contenido, 20), titulo, JOptionPane.PLAIN_MESSAGE);
    }

    private static void mostrarResultado(String titulo, String resultado, boolean correcto, String contenido) {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        JLabel encabezado = etiqueta(resultado, 20, correcto ? new Color(21, 128, 61) : new Color(185, 28, 28));
        encabezado.setFont(encabezado.getFont().deriveFont(Font.BOLD));
        panel.add(encabezado, BorderLayout.NORTH);
        panel.add(areaTexto(contenido, 13), BorderLayout.CENTER);
        JOptionPane.showMessageDialog(ventana, panel, titulo,
                correcto ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
    }

    public static void mostrarInformacion() {
        mostrarContenido("Información y seguridad", 
                "PROYECTO 3 · DETECTOR DE CAMBIOS CON SHA-256\n"
                + "\n"
                + "OBJETIVO\n"
                + "Calcular, almacenar y comparar huellas digitales de archivos.\n"
                + "\n"
                + "SHA-256 E INTEGRIDAD\n"
                + "SHA-256 genera un resumen de 256 bits (64 caracteres hexadecimales).\n"
                + "Si dos huellas difieren, los contenidos no son iguales. Si coinciden,\n"
                + "hay evidencia de integridad respecto a una referencia confiable.\n"
                + "\n"
                + "EFECTO AVALANCHA\n"
                + "Una modificación de un solo bit normalmente altera muchos bits\n"
                + "de la huella, debido a las transformaciones internas de SHA-256.\n"
                + "\n"
                + "LECTURA POR BLOQUES\n"
                + "Se utilizan bloques de hasta 8192 bytes para no cargar todo\n"
                + "el archivo en memoria. SwingWorker procesa los archivos fuera\n"
                + "del hilo de la interfaz gráfica.\n"
                + "\n"
                + "PORTABILIDAD\n"
                + "La huella depende de los bytes, no del nombre ni de la ubicación.\n"
                + "Los identificadores del manifiesto son independientes de las rutas.\n"
                + "El manifiesto y el historial se guardan en el directorio de trabajo.\n"
                + "\n"
                + "ADVERTENCIA DE SEGURIDAD\n"
                + "Un hash detecta cambios si el manifiesto es confiable. Si una\n"
                + "persona modifica tanto el archivo como el manifiesto, la\n"
                + "comparación por sí sola no demuestra autenticidad.\n"
                + "\n"
                + "LIMITACIONES\n"
                + "No cifra, no impide cambios ni identifica quién los realizó.\n"
                + "El manifiesto y el historial no están firmados. No se garantiza\n"
                + "un resultado consistente si un archivo cambia mientras se lee.\n"
                + "No verifica archivos de forma automática o continua.\n"
                + "\n"
                + "TECNOLOGÍAS: Java 8 o posterior, MessageDigest, SHA-256, InputStream,\n"
                + "conversión hexadecimal, Properties, Java Swing y Visual Studio Code.\n");
    }

    public static void mostrarError(Throwable e) {
        String mensaje;
        if (e instanceof NoSuchFileException) mensaje = "El archivo no existe o dejó de estar disponible.";
        else if (e instanceof AccessDeniedException) mensaje = "No tienes permisos para acceder al archivo.";
        else if (e instanceof IOException) mensaje = "No se pudo leer o guardar un archivo. Comprueba los permisos y la ubicación.";
        else mensaje = "No se pudo completar la operación.";
        JOptionPane.showMessageDialog(ventana, mensaje + "\n\nDetalle: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static final class Generacion {
        private final String hash;
        private final long tamano;
        private final boolean guardado;
        private Generacion(String hash, long tamano, boolean guardado) {
            this.hash = hash;
            this.tamano = tamano;
            this.guardado = guardado;
        }
        String hash() { return hash; }
        long tamano() { return tamano; }
        boolean guardado() { return guardado; }
    }
    private static final class Verificacion {
        private final String original;
        private final String actual;
        private final long tamano;
        private final boolean integro;
        private final String aviso;
        private Verificacion(String original, String actual, long tamano, boolean integro, String aviso) {
            this.original = original;
            this.actual = actual;
            this.tamano = tamano;
            this.integro = integro;
            this.aviso = aviso;
        }
        String original() { return original; }
        String actual() { return actual; }
        long tamano() { return tamano; }
        boolean integro() { return integro; }
        String aviso() { return aviso; }
    }
}



