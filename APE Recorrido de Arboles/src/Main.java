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
                    return; // Sale directamente
                default:
                    System.out.println("\n" + PURPLE + " " + BLUE + "Opción no válida." + RESET);
                    break; // Solo muestra mensaje y vuelve al menú
            }

        } while (true);
    }

    private static void mostrarTitulo() {
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(PURPLE_BOLD + "        RECORRIDOS DE ÁRBOLES BINARIOS        " + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(LIGHT_BLUE + "  Algoritmos: Preorden • Inorden • Postorden • Niveles  " + RESET);
        System.out.println();
    }

    private static void procesarArchivoSeleccionado() {
        limpiarConsola();
        System.out.println("\n" + PURPLE_BOLD + " SELECCIÓN DE ARCHIVO" + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);

        File carpeta = new File(DATA_FOLDER);

        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.out.println("\n" + PURPLE + "  " + BLUE + "La carpeta 'data' no existe." + RESET);
            System.out.println(CYAN + "Creando carpeta 'data'..." + RESET);
            if (carpeta.mkdirs()) {
                System.out.println(PURPLE + " " + BLUE + "Carpeta creada. Coloque archivos .txt en ella." + RESET);
            }
            System.out.println("\n" + BLUE + "Volviendo al menú..." + RESET);
            return;
        }

        File[] archivos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));

        if (archivos == null || archivos.length == 0) {
            System.out.println("\n" + PURPLE + " " + BLUE + "No hay archivos .txt en la carpeta 'data'." + RESET);
            System.out.println(CYAN + "\nFormato requerido:" + RESET);
            System.out.println(PURPLE + "   Línea 1: " + BLUE + "número de nodos" + RESET);
            System.out.println(PURPLE + "   Líneas siguientes: " + BLUE + "id;valor;izquierda;derecha" + RESET);
            System.out.println("\n" + BLUE + "Volviendo al menú..." + RESET);
            return;
        }

        System.out.println("\n" + PURPLE_BOLD + "ARCHIVOS DISPONIBLES:" + RESET);
        System.out.println(PURPLE_BOLD + "──────────────────────────────────────" + RESET);

        for (int i = 0; i < archivos.length; i++) {
            System.out.printf(LIGHT_BLUE + "%2d. " + CYAN + "%-30s" + RESET + "\n",
                    i + 1, archivos[i].getName());
        }

        System.out.println(PURPLE_BOLD + "──────────────────────────────────────" + RESET);
        System.out.println(LIGHT_BLUE + " 0. " + CYAN + "Cancelar" + RESET);
        System.out.println(PURPLE_BOLD + "──────────────────────────────────────" + RESET);

        System.out.print("\n" + BLUE_BOLD + "Seleccione el archivo a procesar (número): " + RESET);

        int seleccion = leerEntero();

        if (seleccion == 0) {
            System.out.println("\n" + PURPLE + "↩️  " + BLUE + "Operación cancelada." + RESET);
            return;
        }

        if (seleccion < 1 || seleccion > archivos.length) {
            System.out.println("\n" + PURPLE + " " + BLUE + "Selección no válida." + RESET);
            return;
        }

        File archivoSeleccionado = archivos[seleccion - 1];
        procesarArchivo(archivoSeleccionado.getPath(), archivoSeleccionado.getName());
    }

    private static void procesarArchivoPorDefecto() {
        limpiarConsola();
        System.out.println("\n" + PURPLE_BOLD + " ARCHIVO POR DEFECTO" + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);

        String archivoDefault = DATA_FOLDER + "arbol_10_nodos.txt";
        File archivo = new File(archivoDefault);

        if (archivo.exists()) {
            procesarArchivo(archivoDefault, "arbol_10_nodos.txt");
        } else {
            System.out.println("\n" + PURPLE + " " + BLUE + "El archivo por defecto no existe." + RESET);
            System.out.println(CYAN + "Ruta esperada: " + PURPLE + archivoDefault + RESET);
            System.out.println("\n" + BLUE + "Use la opción 1 para seleccionar otro archivo." + RESET);
            System.out.println(BLUE + "Volviendo al menú..." + RESET);
        }
    }

    private static void procesarArchivo(String rutaCompleta, String nombreArchivo) {
        limpiarConsola();

        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(PURPLE_BOLD + "          PROCESANDO: " + nombreArchivo.toUpperCase() + "         " + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);

        try {
            BinaryTree tree = TreeFileReader.readTreeFromFile(rutaCompleta);
            mostrarRecorridosColoridos(tree, nombreArchivo);

        } catch (IOException e) {
            System.out.println("\n" + PURPLE + " " + BLUE + "ERROR al leer el archivo:" + RESET);
            System.out.println(CYAN + "   " + e.getMessage() + RESET);
            System.out.println("\n" + BLUE + "Volviendo al menú..." + RESET);
        } catch (NumberFormatException e) {
            System.out.println("\n" + PURPLE + " " + BLUE + "ERROR de formato:" + RESET);
            System.out.println(CYAN + "   El archivo contiene datos no numéricos" + RESET);
            System.out.println(CYAN + "   Formato esperado: " + PURPLE + "id;valor;izq;der" + RESET);
            System.out.println("\n" + BLUE + "Volviendo al menú..." + RESET);
        } catch (Exception e) {
            System.out.println("\n" + BLUE + "ERROR inesperado:" + RESET);
            System.out.println(CYAN + "   " + e.getMessage() + RESET);
            System.out.println("\n" + BLUE + "Volviendo al menú..." + RESET);
        }
    }

    private static void mostrarRecorridosColoridos(BinaryTree tree, String nombreArchivo) {
        System.out.println();

        List<Integer> preorden = tree.preorder();
        System.out.println(LIGHT_BLUE + "🟣 PREORDEN " + PURPLE + "(Raíz • Izquierda • Derecha):" + RESET);
        System.out.println(CYAN + "   " + formatSequenceColorida(preorden, PURPLE) + RESET);
        System.out.println();

        List<Integer> inorden = tree.inorder();
        System.out.println(LIGHT_BLUE + "🔵 INORDEN  " + PURPLE + "(Izquierda • Raíz • Derecha):" + RESET);
        System.out.println(CYAN + "   " + formatSequenceColorida(inorden, BLUE) + RESET);
        System.out.println();

        List<Integer> postorden = tree.postorder();
        System.out.println(LIGHT_BLUE + "💜 POSTORDEN " + PURPLE + "(Izquierda • Derecha • Raíz):" + RESET);
        System.out.println(CYAN + "   " + formatSequenceColorida(postorden, LIGHT_PURPLE) + RESET);
        System.out.println();

        List<Integer> niveles = tree.levelOrder();
        System.out.println(LIGHT_BLUE + "🌊 POR NIVELES " + PURPLE + "(Recorrido en amplitud):" + RESET);
        System.out.println(CYAN + "   " + formatSequenceColorida(niveles, CYAN) + RESET);
        System.out.println();

        System.out.println(PURPLE_BOLD + "──────────────────────────────────────" + RESET);
        System.out.println(LIGHT_BLUE + " INFORMACIÓN DEL ÁRBOL:" + RESET);
        System.out.println(PURPLE_BOLD + "──────────────────────────────────────" + RESET);
        System.out.printf(CYAN + "   • Archivo: " + PURPLE + "%-30s" + RESET + "\n", nombreArchivo);
        System.out.printf(CYAN + "   • Total nodos: " + PURPLE + "%-28d" + RESET + "\n", preorden.size());
        System.out.printf(CYAN + "   • Raíz: " + PURPLE + "%-32d" + RESET + "\n",
                niveles.isEmpty() ? 0 : niveles.get(0));
        System.out.println(PURPLE_BOLD + "──────────────────────────────────────" + RESET);
        System.out.println("\n" + BLUE + "Volviendo al menú principal..." + RESET);
    }

    private static String formatSequenceColorida(List<Integer> lista, String color) {
        StringBuilder sb = new StringBuilder();
        int maxPorLinea = 10; // Máximo 10 números por línea
        int contador = 0;

        for (int i = 0; i < lista.size(); i++) {
            sb.append(color).append(lista.get(i)).append(RESET);
            contador++;

            if (i < lista.size() - 1) {
                sb.append(BLUE).append(" → ").append(RESET);
            }

            if (contador >= maxPorLinea && i < lista.size() - 1) {
                sb.append("\n   ");
                contador = 0;
            }
        }
        return sb.toString();
    }

    private static void mostrarDespedida() {
        limpiarConsola();

        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);
        System.out.println(PURPLE_BOLD + "                     Fin del Programa...                     " + RESET);
        System.out.println(PURPLE_BOLD + "══════════════════════════════════════════════════════" + RESET);

        System.out.println("\n" + CYAN + "╔══════════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + "║" + PURPLE_BOLD + UNDERLINE + "             BENDICIONES ABUNDANTES              " + RESET + CYAN + "║" + RESET);
        System.out.println(CYAN + "║" + RESET + "                                                    " + CYAN + "║" + RESET);
        System.out.println(CYAN + "╚══════════════════════════════════════════════════════╝" + RESET);

        System.out.println(PURPLE + "..." + RESET);
    }

    private static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(BLUE + "Entrada inválida. Ingrese un número: " + CYAN);
            }
        }
    }

    private static void limpiarConsola() {
        // Limpia solo algunas líneas en lugar de 50
        for (int i = 0; i < 10; i++) {
            System.out.println();
        }
    }
}