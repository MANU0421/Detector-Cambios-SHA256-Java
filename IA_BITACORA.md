# BITÁCORA DE USO DE INTELIGENCIA ARTIFICIAL

**Proyecto:** Detector de cambios en archivos mediante SHA-256  
**Materia:** Criptografía  
**Docente:** Erick Téllez Vera  
**Fecha de elaboración:** 30 de noviembre de 2026

**Integrantes:**
- Montserrat Pucheta Conchi
- José Manuel Rodríguez González
- Guadalupe Teoba Comi

---

## Registro 1. Análisis de la arquitectura y funcionamiento del sistema

**Fecha:** 18/11/2026

**Herramienta de IA utilizada:** ChatGPT.

**Pregunta o instrucción proporcionada a la IA:**

Analiza el diseño de una aplicación en Java cuya función sea detectar modificaciones en archivos mediante SHA-256. ¿Qué componentes debería tener para separar el cálculo de las huellas, el almacenamiento en el manifiesto, la verificación de integridad y el historial de operaciones? Propón una estructura lógica de funcionamiento, explica cómo se comunicarían sus componentes y señala qué problemas podrían aparecer si todas estas responsabilidades se concentran en una sola clase.

**Resumen de la respuesta de la IA:**

La IA explicó que un sistema de estas características debe organizar sus operaciones de manera que cada componente tenga una responsabilidad definida. Identificó como funciones principales el cálculo de las huellas SHA-256, el almacenamiento de los resultados en un manifiesto, la comparación de las huellas durante la verificación y el registro de las operaciones realizadas.

También señaló que separar estas responsabilidades facilita el mantenimiento del programa, permite localizar errores con mayor facilidad y evita que una modificación en una función afecte innecesariamente a las demás.

**¿Qué verificó el alumno?**

Se revisaron los requisitos funcionales del proyecto para identificar las operaciones que debe realizar el programa y la relación que existe entre ellas. Se tomó como referencia el flujo de trabajo establecido: seleccionar un archivo, calcular su huella, almacenarla y posteriormente compararla para determinar si su contenido ha cambiado.

**¿Qué cambió o decidió el equipo?**

Se decidió mantener como prioridad la separación lógica de las operaciones principales del sistema y procurar que cada función tenga un propósito definido. También se consideró importante conservar un flujo de trabajo sencillo para que el usuario pueda generar y verificar huellas sin confusiones.

**¿Qué aprendió?**

Se comprendió que la organización interna de un programa influye directamente en su mantenimiento y funcionamiento. Separar las responsabilidades permite desarrollar una aplicación más ordenada y facilita la identificación de posibles errores.

---

## Registro 2. Evaluación del proceso de cálculo de huellas SHA-256

**Fecha:** 20/11/2026

**Herramienta de IA utilizada:** ChatGPT.

**Pregunta o instrucción proporcionada a la IA:**

Para nuestro detector de cambios estamos utilizando SHA-256 mediante la clase MessageDigest de Java. Analiza qué consideraciones debemos tener al calcular la huella de archivos de diferentes tamaños. ¿Por qué es recomendable leer los archivos por bloques en lugar de cargarlos completamente en memoria? Explica qué errores de implementación podrían provocar que el resumen calculado no corresponda al contenido real del archivo y cómo podríamos comprobar que el procedimiento funciona correctamente.

**Resumen de la respuesta de la IA:**

La IA explicó que la clase MessageDigest de Java permite calcular resúmenes criptográficos utilizando algoritmos como SHA-256. Indicó que el contenido del archivo debe procesarse completamente para obtener una huella correcta y que una lectura incompleta podría generar resultados incorrectos.

También explicó que leer los archivos por bloques permite procesar información de diferentes tamaños sin necesidad de cargar todo el contenido en la memoria. Entre los aspectos que deben considerarse mencionó la correcta lectura del archivo, la actualización del objeto MessageDigest y la conversión del resultado binario a una representación hexadecimal.

**¿Qué verificó el alumno?**

Se analizaron los requisitos técnicos relacionados con el cálculo de las huellas digitales y el uso de SHA-256 en Java. Se identificó la importancia de que el procedimiento considere todos los datos del archivo y de que el resultado pueda representarse de manera uniforme para facilitar su almacenamiento y comparación.

**¿Qué cambió o decidió el equipo?**

Se estableció como criterio de revisión que el cálculo de las huellas debe contemplar archivos de diferentes tamaños y que el resultado debe almacenarse correctamente para utilizarlo posteriormente durante la verificación. También se consideró necesario incluir pruebas que permitan comprobar que un archivo sin modificaciones conserva su huella.

**¿Qué aprendió?**

Se comprendió que SHA-256 genera un resumen de longitud fija de 256 bits a partir del contenido procesado. Además, se identificó que la lectura por bloques es una alternativa adecuada para trabajar con archivos grandes y reducir el consumo de memoria.

---

## Registro 3. Análisis de la confiabilidad del manifiesto y posibles vulnerabilidades

**Fecha:** 25/11/2026

**Herramienta de IA utilizada:** ChatGPT.

**Pregunta o instrucción proporcionada a la IA:**

Nuestro programa almacena las huellas SHA-256 de los archivos en un manifiesto local para posteriormente verificar si han sido modificados. Desde una perspectiva de seguridad informática, analiza qué sucedería si una persona pudiera modificar tanto el archivo original como su huella almacenada en el manifiesto. ¿Qué limitaciones tiene este mecanismo para garantizar la integridad y qué medidas adicionales podrían implementarse para proteger el manifiesto? Distingue entre detectar modificaciones y demostrar la autenticidad de un archivo.

**Resumen de la respuesta de la IA:**

La IA explicó que el manifiesto es una parte fundamental del proceso de verificación, debido a que contiene las huellas originales que sirven como referencia para detectar modificaciones. Sin embargo, señaló que si una persona tiene acceso para modificar tanto el archivo como el manifiesto, podría sustituir también la huella almacenada y evitar que el programa identifique el cambio.

Como medida adicional, recomendó proteger el manifiesto contra modificaciones no autorizadas y explicó que SHA-256 permite comprobar la integridad del contenido, pero no garantiza por sí solo la autenticidad de un archivo.

**¿Qué verificó el alumno?**

Se revisó el funcionamiento esperado del almacenamiento de huellas y se analizó la relación entre el archivo seleccionado y el valor registrado en el manifiesto. Se identificó que la confiabilidad del resultado depende de que la huella utilizada como referencia no haya sido alterada.

**¿Qué cambió o decidió el equipo?**

Se decidió considerar la protección del manifiesto como una limitación importante del sistema. También se determinó que la documentación debe explicar que el programa permite detectar modificaciones mediante la comparación de huellas, pero no garantiza la autenticidad del archivo cuando el manifiesto también puede ser manipulado.

**¿Qué aprendió?**

Se identificó que un algoritmo criptográfico no resuelve por sí solo todos los problemas de seguridad. Para que una verificación de integridad sea confiable, también debe protegerse la información utilizada como referencia.

---

## Registro 4. Diseño de pruebas para comprobar la confiabilidad del sistema

**Fecha:** 25/11/2026

**Herramienta de IA utilizada:** ChatGPT.

**Pregunta o instrucción proporcionada a la IA:**

Diseña una estrategia de pruebas para evaluar un detector de modificaciones de archivos basado en SHA-256 desarrollado en Java. Incluye escenarios normales, casos límite y situaciones de error: archivos vacíos, archivos pequeños, archivos grandes, archivos modificados, rutas inexistentes y archivos que no se encuentran registrados en el manifiesto. Para cada escenario indica el procedimiento, el resultado esperado y qué comportamiento del programa permitiría considerar que la prueba fue satisfactoria. No inventes resultados; únicamente plantea los casos que debemos ejecutar.

**Resumen de la respuesta de la IA:**

La IA propuso diferentes escenarios para evaluar el comportamiento del sistema. Entre ellos incluyó la generación de una huella para un archivo, la verificación de un archivo que no ha cambiado, la modificación de una copia para comprobar si se detecta la diferencia y el procesamiento de archivos de distintos tamaños.

También recomendó considerar situaciones como archivos vacíos, rutas inexistentes y archivos que todavía no cuentan con una huella registrada. Para cada caso explicó que debe definirse un resultado esperado y compararlo con el comportamiento obtenido durante la ejecución.

**¿Qué verificó el alumno?**

Se revisaron las pruebas solicitadas en las especificaciones del proyecto y se identificaron los escenarios necesarios para evaluar las funciones principales. Se distinguieron las pruebas de funcionamiento normal de los casos límite y las situaciones en las que el programa debe mostrar mensajes de error.

**¿Qué cambió o decidió el equipo?**

Se organizó una propuesta de pruebas que contempla tanto la detección de modificaciones como el comportamiento del sistema ante diferentes condiciones de los archivos. Se consideró importante documentar los resultados obtenidos durante las ejecuciones para contar con evidencias del funcionamiento real.

**¿Qué aprendió?**

Se comprendió que una aplicación no debe evaluarse únicamente con ejemplos sencillos. También es necesario considerar situaciones poco habituales para identificar errores y comprobar que el programa responde correctamente ante diferentes condiciones.

---

## Registro 5. Evaluación del manejo de errores y consistencia de la información

**Fecha:** 27/11/2026

**Herramienta de IA utilizada:** ChatGPT.

**Pregunta o instrucción proporcionada a la IA:**

Evalúa los posibles problemas que puede presentar una aplicación Java que registra huellas SHA-256 en un manifiesto y conserva un historial de verificaciones. ¿Cómo debería comportarse si el manifiesto no existe, está vacío, contiene información incorrecta o no puede modificarse por falta de permisos? También analiza qué debería ocurrir cuando se intenta verificar un archivo que ya no está disponible. Propón criterios para evitar registros inconsistentes y proporcionar mensajes de error comprensibles al usuario.

**Resumen de la respuesta de la IA:**

La IA explicó que el programa debe contemplar situaciones en las que los archivos o el manifiesto no estén disponibles. También señaló que pueden presentarse problemas relacionados con permisos de lectura y escritura, información incompleta o rutas incorrectas.

Como recomendaciones, mencionó la validación de las rutas, la comprobación de las operaciones antes de registrar sus resultados y la utilización de mensajes que permitan identificar claramente el problema. Asimismo, destacó que el historial debe reflejar las operaciones que realmente se realizaron y no registrar verificaciones como exitosas cuando ocurrió algún error.

**¿Qué verificó el alumno?**

Se analizaron los escenarios de error que podrían afectar el funcionamiento del sistema y se identificó la importancia de considerar tanto el manifiesto como los archivos que se desean verificar. También se revisaron los requisitos relacionados con la presentación de mensajes claros al usuario.

**¿Qué cambió o decidió el equipo?**

Se estableció como criterio que las operaciones deben validar previamente la disponibilidad de los archivos y la información necesaria para realizar una verificación. También se consideró importante diferenciar los resultados satisfactorios de los errores para evitar que el historial presente información confusa.

**¿Qué aprendió?**

Se comprendió que el manejo de errores es necesario para mantener la confiabilidad de una aplicación. Una herramienta debe informar cuando una operación no puede completarse y evitar presentar resultados incorrectos como si fueran verificaciones satisfactorias.

---

## Registro 6. Revisión de las limitaciones y alcance de seguridad del proyecto

**Fecha:** 28/11/2026

**Herramienta de IA utilizada:** ChatGPT.

**Pregunta o instrucción proporcionada a la IA:**

Realiza una evaluación técnica del alcance de un sistema local que utiliza SHA-256 para detectar modificaciones en archivos. Explica qué propiedades de seguridad proporciona este algoritmo, cuáles no proporciona y qué riesgos permanecen aunque la comparación de huellas funcione correctamente. Considera aspectos como colisiones, manipulación del manifiesto, autenticidad, disponibilidad y protección de la información. Finalmente, establece qué afirmaciones sería correcto realizar sobre nuestro programa y cuáles serían exageradas o técnicamente incorrectas.

**Resumen de la respuesta de la IA:**

La IA explicó que SHA-256 genera un resumen de longitud fija de 256 bits y permite detectar modificaciones en el contenido de los archivos mediante la comparación de huellas. También aclaró que las colisiones son teóricamente posibles, aunque encontrarlas resulta extremadamente difícil con los conocimientos y recursos actuales.

Además, señaló que SHA-256 no cifra los archivos, no impide que sean modificados y tampoco garantiza por sí solo su autenticidad o disponibilidad. Por esta razón, indicó que es importante explicar que el sistema funciona como una herramienta de comprobación de integridad y no como una solución completa de seguridad informática.

**¿Qué verificó el alumno?**

Se contrastaron las características generales de SHA-256 con el propósito establecido para el proyecto. Se identificó que las funciones del sistema están orientadas a calcular y comparar huellas digitales, por lo que sus resultados deben interpretarse dentro de ese alcance.

**¿Qué cambió o decidió el equipo?**

Se decidió presentar las capacidades y limitaciones del programa de manera clara en la documentación. Se consideró importante evitar afirmar que el sistema protege completamente los archivos o impide cualquier modificación, ya que su función principal consiste en identificar diferencias entre las huellas calculadas y las almacenadas.

**¿Qué aprendió?**

Se comprendió la diferencia entre integridad, autenticidad y confidencialidad. También se identificó que SHA-256 es útil para detectar cambios en los archivos, pero debe utilizarse dentro de un mecanismo que proteja adecuadamente la información de referencia.

---

## Reflexión final del equipo

Durante el desarrollo del proyecto, la inteligencia artificial se utilizó como una herramienta de apoyo para analizar aspectos técnicos relacionados con el funcionamiento del detector de cambios en archivos mediante SHA-256. Sus aportaciones permitieron profundizar en la organización del programa, el cálculo de huellas digitales, la protección del manifiesto, el diseño de pruebas y las limitaciones del algoritmo.

El uso de esta herramienta también permitió identificar diferentes situaciones que deben considerarse durante el desarrollo de una aplicación de este tipo, especialmente aquellas relacionadas con la integridad de la información, el manejo de errores y la confiabilidad de las verificaciones.

Sin embargo, las respuestas proporcionadas por la IA se consideraron como orientaciones y no como resultados definitivos. Fue necesario analizar las recomendaciones y relacionarlas con los objetivos y requisitos establecidos para el proyecto.

Como equipo, reconocemos que la inteligencia artificial puede facilitar la comprensión de conceptos y apoyar la toma de decisiones técnicas, pero no sustituye el trabajo de programación, las pruebas ni el aprendizaje de los integrantes. La responsabilidad de comprobar el funcionamiento del sistema y comprender las decisiones tomadas corresponde a quienes desarrollamos el proyecto.
