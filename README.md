# Detector de cambios en archivos con SHA-256

## 1. Descripción del proyecto

El proyecto **Detector de cambios en archivos con SHA-256** es una aplicación desarrollada en Java que permite verificar la integridad de archivos digitales mediante la generación y comparación de huellas digitales criptográficas.

Utiliza el algoritmo SHA-256 para calcular una huella del contenido de cada archivo. Esta información se almacena en un manifiesto para posteriormente compararla con una nueva huella y determinar si el archivo conserva su contenido original o ha sufrido modificaciones.

La aplicación cuenta con una interfaz gráfica que facilita la selección de archivos, el registro de referencias, la verificación de integridad y la consulta del historial de operaciones.

## 2. Objetivo general

Desarrollar una aplicación en Java que permita verificar la integridad de archivos digitales mediante el cálculo, almacenamiento y comparación de huellas SHA-256, facilitando la identificación de modificaciones en su contenido.

## 3. Características principales

- Generación de huellas digitales mediante SHA-256.
- Selección de archivos desde la computadora.
- Registro de identificadores y huellas digitales.
- Validación para evitar identificadores duplicados.
- Verificación de integridad mediante comparación de huellas.
- Detección de archivos modificados.
- Almacenamiento de referencias en un manifiesto.
- Registro de operaciones en un historial.
- Consulta de archivos registrados y verificaciones realizadas.
- Procesamiento de archivos mediante bloques de 8192 bytes.
- Interfaz gráfica desarrollada con Java Swing.

## 4. Tecnologías utilizadas

- **Lenguaje:** Java.
- **Versión de compatibilidad:** Java 8.
- **JDK utilizado:** Eclipse Temurin JDK 21.
- **Entornos de desarrollo:** Visual Studio Code y Eclipse.
- **Algoritmo criptográfico:** SHA-256.
- **Interfaz gráfica:** Java Swing y AWT.
- **Sistema operativo:** Windows.
- **Control de versiones:** GitHub.

## 5. Estructura del proyecto

El código fuente está organizado en cuatro clases principales, cada una encargada de una función específica.

```text
Detector-SHA256/
│
├── src/
│   ├── App.java
│   ├── CalculadorSHA256.java
│   ├── GestorManifiesto.java
│   └── Historial.java
│
├── build8/
│
├── DetectorSHA256.jar
│
├── Ejecutar.bat
│
├── README.md
│
└── .gitignore
```

### Descripción de las clases

| Clase | Función |
|---|---|
| App.java | Administra la interfaz gráfica, el menú principal y la coordinación de las operaciones. |
| CalculadorSHA256.java | Lee los archivos por bloques, calcula la huella SHA-256 y la convierte a formato hexadecimal. |
| GestorManifiesto.java | Administra el almacenamiento y recuperación de referencias, además de validar identificadores duplicados. |
| Historial.java | Registra y permite consultar las operaciones de verificación realizadas. |

## 6. Funcionamiento del programa

La aplicación cuenta con dos procesos principales:

### 6.1. Generación de huellas digitales

1. El usuario selecciona la opción para generar una huella.
2. Selecciona un archivo de su computadora.
3. El programa comprueba que el archivo exista y pueda leerse.
4. Solicita un identificador para registrar el archivo.
5. Valida que el identificador no esté registrado anteriormente.
6. Calcula la huella digital utilizando SHA-256.
7. Convierte el resultado a una cadena hexadecimal de 64 caracteres.
8. Almacena el identificador y la huella en el manifiesto.
9. Muestra el resultado de la operación.

### 6.2. Verificación de integridad

1. El usuario selecciona la opción de verificar un archivo.
2. Elige una referencia previamente registrada.
3. Selecciona el archivo que desea comprobar.
4. El programa calcula nuevamente su huella SHA-256.
5. Compara la huella actual con la referencia almacenada.
6. Si ambas coinciden, muestra el mensaje **ARCHIVO ÍNTEGRO**.
7. Si son diferentes, muestra **CAMBIO DETECTADO**.
8. Registra la fecha, el archivo, las huellas comparadas y el resultado en el historial.

## 7. Requisitos para ejecutar el proyecto

Antes de ejecutar el programa es necesario contar con:

- Sistema operativo Windows.
- Java Development Kit (JDK) 8 o posterior.
- Windows PowerShell.
- Permisos de lectura y escritura en la carpeta del proyecto.

La aplicación funciona localmente y no requiere conexión a Internet, servidores externos ni bibliotecas adicionales.

## 8. Compilación y ejecución

### Paso 1. Descargar el proyecto

Descargar o clonar el repositorio desde GitHub y extraer los archivos en una carpeta de la computadora.

### Paso 2. Abrir PowerShell

Abrir Windows PowerShell dentro de la carpeta principal del proyecto.

### Paso 3. Crear el directorio de compilación

Ejecutar el siguiente comando:

```powershell
New-Item -ItemType Directory -Path build8 -Force
```

### Paso 4. Compilar el código fuente

Ejecutar el comando:

```powershell
javac --release 8 -encoding UTF-8 -d build8 (Get-ChildItem .\src\*.java).FullName
```

### Paso 5. Generar el archivo JAR

Ejecutar:

```powershell
jar cfe DetectorSHA256.jar App -C build8 .
```

### Paso 6. Ejecutar el programa

Para iniciar la aplicación, utilizar:

```powershell
java -jar .\DetectorSHA256.jar
```

También es posible iniciar el programa haciendo doble clic en el archivo `Ejecutar.bat`, desde el explorador de archivos de Windows.

## 9. Pruebas realizadas

Se realizaron pruebas para comprobar el funcionamiento del detector de cambios mediante diferentes archivos y condiciones.

| Prueba | Entrada | Resultado esperado |
|---|---|---|
| 1 | Original.txt (47 bytes). | Generar una huella de 64 caracteres. |
| 2 | Archivo original sin modificaciones. | Obtener el mensaje ARCHIVO ÍNTEGRO. |
| 3 | Copia.txt modificado. | Detectar una diferencia entre las huellas. |
| 4 | ArchivoGrande.bin (100 MiB). | Generar correctamente una huella. |
| 5 | Validación mediante PowerShell. | Obtener la misma huella que en Java. |
| 6 | Archivo renombrado. | Conservar la misma huella digital. |
| 7 | Identificador duplicado. | Rechazar el registro duplicado. |
| 8 | Archivo vacío. | Generar una huella válida. |

Las pruebas permitieron comprobar la generación de huellas, la detección de modificaciones y el procesamiento de archivos de diferentes tamaños.

## 10. Limitaciones y seguridad

El programa permite detectar modificaciones en el contenido de los archivos mediante la comparación de huellas SHA-256. Sin embargo, presenta algunas limitaciones:

- No cifra el contenido de los archivos.
- No impide que los documentos sean modificados o eliminados.
- No identifica a la persona que realizó los cambios.
- No garantiza por sí solo la autenticidad de los archivos.
- No realiza supervisión automática o continua.
- Si una persona modifica tanto el archivo como la huella almacenada en el manifiesto, podría engañar al sistema.

Por ello, es importante conservar las referencias originales en un lugar seguro y utilizar mecanismos adicionales, como las firmas digitales, cuando se requiera mayor protección.

## 11. Repositorio del proyecto

El código fuente y los archivos correspondientes al proyecto se encuentran disponibles en el siguiente repositorio:

[Detector-SHA256 en GitHub](https://github.com/221u0511-hash/Detector-SHA256)

## 12. Autores

Proyecto desarrollado por estudiantes de Ingeniería Informática del Instituto Tecnológico Superior de San Andrés Tuxtla, para la asignatura de Criptografía.

- Monserrat Pucheta Conchi.
- Guadalupe Teoba Comí.
- José Manuel Rodríguez González.

**Docente:** Erick de Jesús Téllez Vera.

**Grupo:** 910 B.

**Periodo:** Agosto – Diciembre 2026.
