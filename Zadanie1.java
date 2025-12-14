import java.util.LinkedList;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class Zadanie1 {
    private TreeNode root;

    public Zadanie1() {
        root = null;
    }

    public void createTestTree() {
        root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
    }

    public void preOrder() {
        System.out.print("PreOrder обход: ");
        preOrderRecursive(root);
        System.out.println();
    }

    private void preOrderRecursive(TreeNode node) {
        if (node == null) return;

        System.out.print(node.val + " ");
        preOrderRecursive(node.left);
        preOrderRecursive(node.right);
    }

    public void inOrder() {
        System.out.print("InOrder обход: ");
        inOrderRecursive(root);
        System.out.println();
    }

    private void inOrderRecursive(TreeNode node) {
        if (node == null) return;

        inOrderRecursive(node.left);
        System.out.print(node.val + " ");
        inOrderRecursive(node.right);
    }

    public void postOrder() {
        System.out.print("PostOrder обход: ");
        postOrderRecursive(root);
        System.out.println();
    }

    private void postOrderRecursive(TreeNode node) {
        if (node == null) return;

        postOrderRecursive(node.left);
        postOrderRecursive(node.right);
        System.out.print(node.val + " ");
    }

    public void levelOrder() {
        System.out.print("LevelOrder обход: ");
        if (root == null) return;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.print(current.val + " ");

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        System.out.println();
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(TreeNode node) {
        if (node == null) return 0;

        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public void insert(int val) {
        root = insertRecursive(root, val);
    }

    private TreeNode insertRecursive(TreeNode node, int val) {
        if (node == null) {
            return new TreeNode(val);
        }

        if (node.left == null) {
            node.left = new TreeNode(val);
        } else if (node.right == null) {
            node.right = new TreeNode(val);
        } else {
            node.left = insertRecursive(node.left, val);
        }

        return node;
    }

    public void displayHeight() {
        System.out.println("Высота дерева: " + height());
    }

    public static void main(String[] args) {
        Zadanie1 tree = new Zadanie1();

        System.out.println("Создание тестового дерева...");
        tree.createTestTree();

        tree.preOrder();
        tree.inOrder();
        tree.postOrder();
        tree.levelOrder();

        tree.displayHeight();

        System.out.println("\n--- Создание другого дерева ---");

        Zadanie1 tree2 = new Zadanie1();
        tree2.insert(10);
        tree2.insert(20);
        tree2.insert(30);
        tree2.insert(40);
        tree2.insert(50);

        tree2.preOrder();
        tree2.inOrder();
        tree2.postOrder();
        tree2.levelOrder();
        tree2.displayHeight();
    }
}