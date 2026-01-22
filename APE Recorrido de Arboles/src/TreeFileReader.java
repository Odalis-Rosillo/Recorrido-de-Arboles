import java.io.*;
import java.util.*;

public class TreeFileReader {

    public static BinaryTree readTreeFromFile(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));

        try {
            // Leer número de nodos
            int n = Integer.parseInt(reader.readLine().trim());
            List<String[]> nodesData = new ArrayList<>();

            // Leer datos de cada nodo
            for (int i = 0; i < n; i++) {
                String line = reader.readLine().trim();
                String[] parts = line.split(";");
                nodesData.add(parts);
            }

            // Construir árbol
            BinaryTree tree = new BinaryTree();
            tree.buildTreeFromData(nodesData);
            return tree;

        } finally {
            reader.close();
        }
    }
}