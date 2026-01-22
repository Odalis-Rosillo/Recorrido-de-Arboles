public class TreeNode {
    private int id;
    private int value;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int id, int value) {
        this.id = id;
        this.value = value;
        this.left = null;
        this.right = null;
    }

    // Getters y Setters
    public int getId() { return id; }
    public int getValue() { return value; }
    public TreeNode getLeft() { return left; }
    public TreeNode getRight() { return right; }

    public void setLeft(TreeNode left) { this.left = left; }
    public void setRight(TreeNode right) { this.right = right; }
}