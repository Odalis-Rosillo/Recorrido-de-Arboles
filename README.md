# Recorridos de Árboles Binarios en Java

Un sistema interactivo por consola desarrollado en Java para procesar estructuras de datos de tipo Árbol Binario. El programa permite cargar la estructura de un árbol desde archivos de texto y visualizar sus diferentes recorridos con una interfaz colorida y amigable.

## Características

  * Carga Dinámica: Lectura de archivos .txt personalizados desde una carpeta local llamada date.
  * Algoritmos de Recorrido:
      * Preorden: Raíz Izquierda  Derecha.
      * Inorden: Izquierda  Raíz  Derecha.
      * Postorden: Izquierda  Derecha  Raíz.
      * Niveles (BFS): Recorrido por amplitud utilizando colas.
  * Interfaz Visual: Menús estilizados con códigos de colores ANSI para una mejor experiencia de usuario.

## Estructura del Proyecto

* BinaryTree.java: Lógica principal del árbol y algoritmos de recorrido.
* TreeNode.java: Definición del nodo (id, valor, hijos).
* TreeFileReader.java: Utilidad para parsear archivos de texto.
* Main.java: Interfaz de usuario y control del flujo.
* /data: Carpeta destinada a almacenar los archivos de entrada .txt.

## Formato de los Archivos de Datos

Para que el programa procese un árbol, el archivo .txt debe seguir esta estructura:

* Primera línea: Un entero que indica el total de nodos.
* Líneas siguientes: Datos del nodo separados por punto y coma ;
    * id;valor;id_izquierdo;id_derecho
* Usa -1 para indicar que un hijo es nulo. 

## Instalación y Ejecución

* Clonar el respositorio
* Preparar los datos: Asegúrate de tener una carpeta llamada data/ en la raíz del proyecto con tus archivos .txt
* Ejecutar la carpeta "Main"

## Contribuciones

* MARTINA ALEJANDRA MALDONADO MACHUCA
* MIGUEL ANGEL VEINTIMILLA ESPARZA
* JOSTIN XAVIER VASQUEZ CALDERON
* DARWIN RICARDO JIMBO JARAMILLO
* ODALIS CAMILA ROSILLO GAONA
