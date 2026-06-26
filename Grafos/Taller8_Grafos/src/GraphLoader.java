import java.nio.file.*;
import java.util.*;
import java.io.IOException;

public class GraphLoader {
    public static Graph loadFromMatrix(String fileName, boolean isDirected) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(fileName));
        int n = lines.size(); // Determina n dinámicamente
        Graph graph = new Graph(n, isDirected);

        for (int i = 0; i < n; i++) {
            // Dividir la línea por espacios o tabulaciones
            String[] values = lines.get(i).trim().split("\\s+");
            for (int j = 0; j < values.length; j++) {
                if (values[j].equals("1")) {
                    graph.addEdge(i, j); // Agrega la arista si hay un 1
                }
            }
        }
        return graph;
    }
}