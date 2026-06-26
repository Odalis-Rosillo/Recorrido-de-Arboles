import java.io.IOException;

public class MainDemo {
    public static void main(String[] args) {
        // Primero verificar si los archivos existen
        checkFiles();

        try {
            System.out.println("=== GRAFO NO DIRIGIDO ===");
            Graph g1 = Graph.loadFromMatrixFile("g_nodirigido_matriz.txt", false);
            g1.bfs(0);
            g1.dfs(0);

            System.out.println("\n=== GRAFO DIRIGIDO ===");
            Graph g2 = Graph.loadFromMatrixFile("g_dirigido_matriz.txt", true);
            g2.bfs(0);
            g2.dfs(0);

            System.out.println("\n=== GRAFO ===");
            Graph g3 = Graph.loadFromMatrixFile("g_grafo_matriz.txt", true);
            g3.bfs(0);
            g3.dfs(0);

        } catch (IOException e) {
            System.out.println("\n=== SOLUCIÓN ALTERNATIVA ===");
            // Si no encuentra los archivos, crear grafos manualmente
            createAndTestSampleGraphs();
        }
    }

    private static void checkFiles() {
        System.out.println("Buscando archivos en: " + System.getProperty("user.dir"));
        java.io.File f1 = new java.io.File("g_nodirigido_matriz.txt");
        java.io.File f2 = new java.io.File("g_dirigido_matriz.txt");
        java.io.File f3 = new java.io.File("g_grafo_matriz.txt");

        System.out.println("g_nodirigido_matriz.txt existe? " + f1.exists());
        System.out.println("g_dirigido_matriz.txt existe? " + f2.exists());
        System.out.println("g_grafo_matriz.txt existe? " + f3.exists());

        if (!f1.exists() || !f2.exists()) {
            System.out.println("\nRECOMENDACIÓN: Coloca los archivos .txt en:");
            System.out.println(System.getProperty("user.dir"));
        }
    }

    private static void createAndTestSampleGraphs() {
        System.out.println("Creando grafos de ejemplo...");

        // Grafo no dirigido de ejemplo
        Graph g1 = new Graph(5, false);
        g1.addEdge(0, 1);
        g1.addEdge(0, 2);
        g1.addEdge(1, 3);
        g1.addEdge(2, 4);
        System.out.println("Grafo no dirigido creado");
        g1.bfs(0);
        g1.dfs(0);

        // Grafo dirigido de ejemplo
        Graph g2 = new Graph(5, true);
        g2.addEdge(0, 1);
        g2.addEdge(0, 2);
        g2.addEdge(1, 3);
        g2.addEdge(2, 4);
        g2.addEdge(4, 0); // ciclo
        System.out.println("\nGrafo dirigido creado");
        g2.bfs(0);
        g2.dfs(0);
    }
}