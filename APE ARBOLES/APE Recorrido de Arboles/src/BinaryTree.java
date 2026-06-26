import com.sun.source.tree.BinaryTree;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static final String DATA_FOLDER = "data/";

    // Códigos de color ANSI
    private static final String RESET = "\u001B[0m";
    private static final String PURPLE_BOLD = "\u001B[1;35m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BLUE_BOLD = "\u001B[1;34m";
    private static final String BLUE = "\u001B[34m";
    private static final String CYAN_BOLD = "\u001B[1;36m";
    private static final String CYAN = "\u001B[36m";
    private static final String LIGHT_PURPLE = "\u001B[95m";
    private static final String LIGHT_BLUE = "\u001B[94m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";
    private static final String UNDERLINE = "\u001B[4m";

    public static void main(String[] args) {
        mostrarMenuColorido();
        scanner.close();
    }

    private static void mostrarMenuColorido() {
        int opcion;

        do {
            limpiarConsola();
            mostrarTitulo();

            System.out.println(PURPLE_BOLD + "╔══════════════════════════════════════════════════════╗" + RESET);
            System.out.println(PURPLE_BOLD + "║" + BLUE_BOLD + "                   MENÚ PRINCIPAL                     " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "╠══════════════════════════════════════════════════════╣" + RESET);
            System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ╔══════════════════════════════════════════╗    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ║" + BLUE_BOLD + "  1. " + CYAN + "Seleccionar y procesar archivo   " + LIGHT_PURPLE + "║    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ╠══════════════════════════════════════════╣    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ║" + BLUE_BOLD + "  2. " + CYAN + "Procesar archivo por defecto     " + LIGHT_PURPLE + "║    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ╠══════════════════════════════════════════╣    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ║" + BLUE_BOLD + "  0. " + CYAN + "Salir                            " + LIGHT_PURPLE + "║    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "    ╚══════════════════════════════════════════╝    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
            System.out.println(PURPLE_BOLD + "╚══════════════════════════════════════════════════════╝" + RESET);

            System.out.print("\n" + BLUE_BOLD + "┌─[" + PURPLE + "Selección" + BLUE_BOLD + "]\n" +
                    BLUE_BOLD + "└──╼ " + CYAN + "Ingrese su opción: " + RESET);

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    procesarArchivoSeleccionado();
                    break;
                case 2:
                    procesarArchivoPorDefecto();
                    break;
                case 0:
                    mostrarDespedida();
                    break;
                default:
                    System.out.println("\n" + PURPLE + "❌ " + BLUE + "Opción no válida. Intente de nuevo." + RESET);
                    pausa();
            }

        } while (opcion != 0);
    }

    private static void mostrarTitulo() {
        // Título sin fondo, solo borde y colores
        System.out.println("\n" + PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(PURPLE_BOLD + "      🏛️  RECORRIDOS DE ÁRBOLES BINARIOS 🏛️       " + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(LIGHT_BLUE + "  Algoritmos: Preorden • Inorden • Postorden • Niveles  " + RESET + "\n");
    }

    private static void procesarArchivoSeleccionado() {
        File carpeta = new File(DATA_FOLDER);

        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.out.println("\n" + PURPLE + "⚠️  " + BLUE + "La carpeta 'data' no existe." + RESET);
            System.out.println(CYAN + "Creando carpeta 'data'..." + RESET);
            if (carpeta.mkdirs()) {
                System.out.println(PURPLE + "✅ " + BLUE + "Carpeta creada. Coloque archivos .txt en ella." + RESET);
            }
            pausa();
            return;
        }

        File[] archivos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));

        if (archivos == null || archivos.length == 0) {
            System.out.println("\n" + PURPLE + "📂 " + BLUE + "No hay archivos .txt en la carpeta 'data'." + RESET);
            System.out.println(CYAN + "\nFormato requerido:" + RESET);
            System.out.println(PURPLE + "   Línea 1: " + BLUE + "número de nodos" + RESET);
            System.out.println(PURPLE + "   Líneas siguientes: " + BLUE + "id;valor;izquierda;derecha" + RESET);
            pausa();
            return;
        }

        System.out.println("\n" + PURPLE_BOLD + "╔══════════════════════════════════════════════════════╗" + RESET);
        System.out.println(PURPLE_BOLD + "║" + BLUE_BOLD + "            ARCHIVOS DISPONIBLES                  " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "╠══════════════════════════════════════════════════════╣" + RESET);

        for (int i = 0; i < archivos.length; i++) {
            System.out.printf(PURPLE_BOLD + "║" + LIGHT_BLUE + "   %2d. " + CYAN + "%-40s" + PURPLE_BOLD + "║\n",
                    i + 1, archivos[i].getName());
        }

        System.out.println(PURPLE_BOLD + "║" + LIGHT_BLUE + "   0. " + CYAN + "Cancelar" +
                " ".repeat(33) + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "╚══════════════════════════════════════════════════════╝" + RESET);

        System.out.print("\n" + BLUE_BOLD + "┌─[" + PURPLE + "Selección de archivo" + BLUE_BOLD + "]\n" +
                BLUE_BOLD + "└──╼ " + CYAN + "Ingrese el número: " + RESET);

        int seleccion = leerEntero();

        if (seleccion == 0) {
            System.out.println("\n" + PURPLE + "↩️  " + BLUE + "Operación cancelada." + RESET);
            pausa();
            return;
        }

        if (seleccion < 1 || seleccion > archivos.length) {
            System.out.println("\n" + PURPLE + "❌ " + BLUE + "Selección no válida." + RESET);
            pausa();
            return;
        }

        File archivoSeleccionado = archivos[seleccion - 1];
        procesarArchivo(archivoSeleccionado.getPath(), archivoSeleccionado.getName());
    }

    private static void procesarArchivoPorDefecto() {
        String archivoDefault = DATA_FOLDER + "arbol_10_nodos.txt";
        File archivo = new File(archivoDefault);

        if (archivo.exists()) {
            procesarArchivo(archivoDefault, "arbol_10_nodos.txt");
        } else {
            System.out.println("\n" + PURPLE + "📄 " + BLUE + "El archivo por defecto no existe." + RESET);
            System.out.println(CYAN + "Ruta esperada: " + PURPLE + archivoDefault + RESET);
            System.out.println("\n" + BLUE + "Use la opción 1 para seleccionar otro archivo." + RESET);
            pausa();
        }
    }

    private static void procesarArchivo(String rutaCompleta, String nombreArchivo) {
        limpiarConsola();

        // Título sin fondo para "PROCESANDO ARCHIVO"
        System.out.println("\n" + PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(PURPLE_BOLD + "          PROCESANDO ARCHIVO: " + nombreArchivo + "         " + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET + "\n");

        try {
            BinaryTree tree = TreeFileReader.readTreeFromFile(rutaCompleta);
            mostrarRecorridosColoridos(tree, nombreArchivo);

        } catch (IOException e) {
            System.out.println("\n" + PURPLE + "❌ " + BLUE + "ERROR al leer el archivo:" + RESET);
            System.out.println(CYAN + "   " + e.getMessage() + RESET);
        } catch (NumberFormatException e) {
            System.out.println("\n" + PURPLE + "❌ " + BLUE + "ERROR de formato:" + RESET);
            System.out.println(CYAN + "   El archivo contiene datos no numéricos" + RESET);
            System.out.println(CYAN + "   Formato esperado: " + PURPLE + "id;valor;izq;der" + RESET);
        } catch (Exception e) {
            System.out.println("\n" + PURPLE + "⚠️  " + BLUE + "ERROR inesperado:" + RESET);
            System.out.println(CYAN + "   " + e.getMessage() + RESET);
        }

        System.out.println("\n" + PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.print(BLUE_BOLD + "\nPresione " + PURPLE + "ENTER" + BLUE_BOLD + " para continuar..." + RESET);
        scanner.nextLine();
    }

    private static void mostrarRecorridosColoridos(BinaryTree tree, String nombreArchivo) {
        System.out.println(PURPLE_BOLD + "\n╔══════════════════════════════════════════════════════╗" + RESET);
        System.out.println(PURPLE_BOLD + "║" + BLUE_BOLD + "            RESULTADOS DE LOS RECORRIDOS            " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "╠══════════════════════════════════════════════════════╣" + RESET);

        List<Integer> preorden = tree.preorder();
        System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "║" + LIGHT_BLUE + "  🟣 " + BLUE_BOLD + "PREORDEN " + PURPLE + "(Raíz - Izquierda - Derecha):" + RESET);
        System.out.println(PURPLE_BOLD + "║" + CYAN + "     " + formatSequenceColorida(preorden, PURPLE) + "      " + PURPLE_BOLD + "║" + RESET);

        List<Integer> inorden = tree.inorder();
        System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "║" + LIGHT_BLUE + "  🔵 " + BLUE_BOLD + "INORDEN  " + PURPLE + "(Izquierda - Raíz - Derecha):" + RESET);
        System.out.println(PURPLE_BOLD + "║" + CYAN + "     " + formatSequenceColorida(inorden, BLUE) + "      " + PURPLE_BOLD + "║" + RESET);

        List<Integer> postorden = tree.postorder();
        System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "║" + LIGHT_PURPLE + "  💜 " + BLUE_BOLD + "POSTORDEN" + PURPLE + "(Izquierda - Derecha - Raíz):" + RESET);
        System.out.println(PURPLE_BOLD + "║" + CYAN + "     " + formatSequenceColorida(postorden, LIGHT_PURPLE) + "      " + PURPLE_BOLD + "║" + RESET);

        List<Integer> niveles = tree.levelOrder();
        System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "║" + LIGHT_BLUE + "  🌊 " + BLUE_BOLD + "POR NIVELES " + PURPLE + "(Recorrido en amplitud):" + RESET);
        System.out.println(PURPLE_BOLD + "║" + CYAN + "     " + formatSequenceColorida(niveles, CYAN) + "      " + PURPLE_BOLD + "║" + RESET);

        System.out.println(PURPLE_BOLD + "║" + RESET + "                                                    " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "╠══════════════════════════════════════════════════════╣" + RESET);

        System.out.println(PURPLE_BOLD + "║" + BLUE_BOLD + "         📋 INFORMACIÓN DEL ÁRBOL            " + PURPLE_BOLD + "║" + RESET);
        System.out.println(PURPLE_BOLD + "╠══════════════════════════════════════════════════════╣" + RESET);
        System.out.printf(PURPLE_BOLD + "║" + CYAN + "   • Archivo: " + PURPLE + "%-35s" + PURPLE_BOLD + "║\n", nombreArchivo);
        System.out.printf(PURPLE_BOLD + "║" + CYAN + "   • Total de nodos: " + PURPLE + "%-29d" + PURPLE_BOLD + "║\n", preorden.size());
        System.out.printf(PURPLE_BOLD + "║" + CYAN + "   • Raíz del árbol: " + PURPLE + "%-29d" + PURPLE_BOLD + "║\n",
                niveles.isEmpty() ? 0 : niveles.get(0));
        System.out.println(PURPLE_BOLD + "╚══════════════════════════════════════════════════════╝" + RESET);
    }

    private static String formatSequenceColorida(List<Integer> lista, String color) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            sb.append(color).append(lista.get(i)).append(RESET);
            if (i < lista.size() - 1) {
                sb.append(BLUE).append(" → ").append(RESET);
            }
        }
        return sb.toString();
    }

    private static void mostrarDespedida() {
        limpiarConsola();

        // Título sin fondo para "ADIÓS"
        System.out.println("\n" + PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(PURPLE_BOLD + "                     🎉 ADIÓS 🎉                     " + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);

        System.out.println("\n" + BLUE + "╔══════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BLUE + "║" + PURPLE + "      Gracias por usar el programa de recorridos      " + BLUE + "║" + RESET);
        System.out.println(BLUE + "║" + PURPLE + "               de árboles binarios!                  " + BLUE + "║" + RESET);
        System.out.println(BLUE + "╚══════════════════════════════════════════════════════╝" + RESET);

        // Cuadro con la frase "Bendiciones Abundantes"
        System.out.println("\n" + CYAN + "╔══════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + "║" + PURPLE_BOLD + UNDERLINE + "             BENDICIONES ABUNDANTES              " + RESET + CYAN + "║" + RESET);
        System.out.println(CYAN + "║" + RESET + "                                                    " + CYAN + "║" + RESET);
        System.out.println(CYAN + "║" + LIGHT_BLUE + "       Que tengas un día lleno de alegría,         " + CYAN + "║" + RESET);
        System.out.println(CYAN + "║" + LIGHT_BLUE + "       éxito en tus proyectos y mucha paz.         " + CYAN + "║" + RESET);
        System.out.println(CYAN + "║" + RESET + "                                                    " + CYAN + "║" + RESET);
        System.out.println(CYAN + "║" + LIGHT_PURPLE + "                ✨ ¡Hasta la próxima! ✨               " + CYAN + "║" + RESET);
        System.out.println(CYAN + "╚══════════════════════════════════════════════════════╝" + RESET);
    }

    private static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(PURPLE + "❌ " + BLUE + "Entrada inválida. Ingrese un número: " + CYAN);
            }
        }
    }

    private static void pausa() {
        System.out.print(BLUE_BOLD + "\nPresione " + PURPLE + "ENTER" + BLUE_BOLD + " para continuar..." + RESET);
        scanner.nextLine();
    }

    private static void limpiarConsola() {
        // Método más simple para limpiar la consola
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}