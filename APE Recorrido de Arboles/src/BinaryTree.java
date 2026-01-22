import java.util.*;

public class BinaryTree {
    private TreeNode root;
    private Map<Integer, TreeNode> nodesMap;

    public BinaryTree() {
        this.root = null;
        this.nodesMap = new HashMap<>();
    }

    public void buildTreeFromData(List<String[]> nodesData) {
        // crear todos los nodos
        for (String[] data : nodesData) {
            int id = Integer.parseInt(data[0]);
            int value = Integer.parseInt(data[1]);
            TreeNode node = new TreeNode(id, value);
            nodesMap.put(id, node);

            if (id == 0) {
                root = node;
            }
        }

        // conectar los nodos
        for (String[] data : nodesData) {
            int id = Integer.parseInt(data[0]);
            int leftId = Integer.parseInt(data[2]);
            int rightId = Integer.parseInt(data[3]);

            TreeNode current = nodesMap.get(id);

            if (leftId != -1) {
                TreeNode leftNode = nodesMap.get(leftId);
                current.setLeft(leftNode);
            }

            if (rightId != -1) {
                TreeNode rightNode = nodesMap.get(rightId);
                current.setRight(rightNode);
            }
        }
    }

    // recorrido por Preorden
    public List<Integer> preorder() {
        List<Integer> result = new ArrayList<>();
        preorderRecursive(root, result);
        return result;
    }

    private void preorderRecursive(TreeNode node, List<Integer> result) {
        if (node != null) {
            result.add(node.getValue());
            preorderRecursive(node.getLeft(), result);
            preorderRecursive(node.getRight(), result);
        }
    }

    // recorrido por Inorden
    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(TreeNode node, List<Integer> result) {
        if (node != null) {
            inorderRecursive(node.getLeft(), result);
            result.add(node.getValue());
            inorderRecursive(node.getRight(), result);
        }
    }

    // recorrido por Postorden
    public List<Integer> postorder() {
        List<Integer> result = new ArrayList<>();
        postorderRecursive(root, result);
        return result;
    }

    private void postorderRecursive(TreeNode node, List<Integer> result) {
        if (node != null) {
            postorderRecursive(node.getLeft(), result);
            postorderRecursive(node.getRight(), result);
            result.add(node.getValue());
        }
    }

    // recorrido por Niveles
    public List<Integer> levelOrder() {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            result.add(current.getValue());

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }

        return result;
    }
}