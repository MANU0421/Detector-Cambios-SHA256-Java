# INSTRUCCIONES DE USO
## Detector de cambios en archivos con SHA-256

### 1. Descripción general

El programa Detector de cambios en archivos con SHA-256 es una aplicación desarrollada en Java que permite comprobar la integridad de archivos digitales mediante la generación y comparación de huellas digitales. Utiliza el algoritmo criptográfico SHA-256 para identificar si el contenido de un archivo ha sido modificado.

### 2. Requisitos previos

Antes de utilizar la aplicación, es necesario contar con los siguientes elementos:

- Sistema operativo Windows.
- Java 8 o una versión posterior.
- JDK instalado, en caso de compilar el código fuente.
- Permisos de lectura y escritura en la carpeta del proyecto.

La aplicación funciona de manera local, por lo que no requiere conexión a Internet ni servidores externos.

### 3. Descarga del proyecto

1. Ingresar al repositorio de GitHub:
   [https://github.com/MANU0421/Detector-Cambios-SHA256-Java](https://github.com/MANU0421/Detector-Cambios-SHA256-Java)
2. Seleccionar la opción **Code**.
3. Descargar el proyecto mediante **Download ZIP**.
4. Extraer el contenido del archivo ZIP en una carpeta de la computadora.
5. Abrir la carpeta principal del proyecto.

### 4. Compilación del programa

Si se desea compilar el código fuente desde cero, se deben seguir estos pasos:

1. Abrir Windows PowerShell dentro de la carpeta principal del proyecto.
2. Crear el directorio donde se almacenarán los archivos compilados:

   ```powershell
   New-Item -ItemType Directory -Path build8 -Force
   ```

3. Compilar los archivos fuente con compatibilidad para Java 8:

   ```powershell
   javac --release 8 -encoding UTF-8 -d build8 (Get-ChildItem .\src\*.java).FullName
   ```

4. Generar el archivo ejecutable JAR:

   ```powershell
   jar cfe DetectorSHA256.jar App -C build8 .
   ```

Al finalizar, se generará el archivo `DetectorSHA256.jar`, que permitirá iniciar la aplicación.

### 5. Ejecución del programa

Existen dos formas de iniciar la aplicación:

**Opción 1. Desde PowerShell**

Ejecutar el siguiente comando dentro de la carpeta principal del proyecto:

```powershell
java -jar .\DetectorSHA256.jar
```

**Opción 2. Mediante el archivo por lotes**

1. Abrir la carpeta del proyecto.
2. Localizar el archivo `Ejecutar.bat`.
3. Hacer doble clic sobre él.
4. Esperar a que aparezca la interfaz gráfica de la aplicación.

### 6. Uso de la aplicación

Una vez iniciada, se mostrará el menú principal, desde el cual se podrán realizar las siguientes operaciones:

#### 6.1. Generar huella digital

1. Seleccionar la opción **Generar huella**.
2. Elegir el archivo que se desea registrar.
3. Proporcionar un identificador para reconocer la referencia.
4. Esperar a que el programa calcule la huella SHA-256.
5. El sistema almacenará el identificador y la huella digital en el manifiesto.
6. Se mostrará el resultado de la operación.

**Importante:** Cada identificador debe ser único. No se permite registrar nuevamente uno que ya se encuentre almacenado.

#### 6.2. Verificar archivo

1. Seleccionar la opción **Verificar archivo**.
2. Elegir una referencia previamente registrada en el manifiesto.
3. Seleccionar el archivo que se desea comprobar.
4. Esperar a que el programa calcule su huella SHA-256.
5. El sistema comparará la huella actual con la referencia almacenada.

Los resultados posibles son:

- **ARCHIVO ÍNTEGRO:** significa que las huellas digitales coinciden y que no se detectaron modificaciones en el contenido del archivo respecto a la referencia registrada.
- **CAMBIO DETECTADO:** significa que las huellas digitales son diferentes, por lo que el contenido del archivo fue modificado respecto a la referencia original.

La operación también queda registrada en el historial de verificaciones.

#### 6.3. Consultar manifiesto

Permite visualizar las referencias almacenadas, incluyendo los identificadores y las huellas SHA-256 registradas.

#### 6.4. Consultar historial

Permite revisar las verificaciones realizadas, mostrando información relacionada con los archivos analizados, las huellas comparadas y los resultados obtenidos.

#### 6.5. Información criptográfica

Permite consultar información relacionada con los conceptos criptográficos utilizados en el proyecto, como las funciones hash y el algoritmo SHA-256.

#### 6.6. Salir

Permite finalizar la ejecución de la aplicación cuando se hayan terminado de realizar las operaciones.

### 7. Recomendaciones de uso

- Utilizar archivos que se encuentren disponibles en la computadora.
- Asignar identificadores diferentes a cada referencia registrada.
- Conservar los archivos originales para realizar comparaciones posteriores.
- No modificar manualmente el manifiesto de huellas digitales.
- Mantener respaldos de las referencias almacenadas.
- Verificar que el archivo seleccionado sea el correspondiente a la referencia que se desea comprobar.

### 8. Consideraciones finales

El programa permite detectar modificaciones en los archivos mediante la comparación de sus huellas digitales SHA-256. Sin embargo, no cifra los archivos, no evita que sean modificados y no identifica a la persona que realizó los cambios.

Para obtener resultados confiables, es importante proteger el manifiesto y conservar referencias originales seguras.
