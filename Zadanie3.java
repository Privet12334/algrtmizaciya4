class BSTNode {
    int val;
    BSTNode left;
    BSTNode right;

    BSTNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class Zadanie3 {
    private BSTNode root;

    public Zadanie3() {
        root = null;
    }

    public void insert(int val) {
        root = insertRecursive(root, val);
    }

    private BSTNode insertRecursive(BSTNode node, int val) {
        if (node == null) {
            return new BSTNode(val);
        }

        if (val < node.val) {
            node.left = insertRecursive(node.left, val);
        } else if (val > node.val) {
            node.right = insertRecursive(node.right, val);
        }

        return node;
    }

    public void buildBSTFromSequence(int[] sequence) {
        for (int num : sequence) {
            insert(num);
        }
    }

    public void inOrder() {
        System.out.print("InOrder (отсортировано): ");
        inOrderRecursive(root);
        System.out.println();
    }

    private void inOrderRecursive(BSTNode node) {
        if (node == null) return;

        inOrderRecursive(node.left);
        System.out.print(node.val + " ");
        inOrderRecursive(node.right);
    }

    public void preOrder() {
        System.out.print("PreOrder: ");
        preOrderRecursive(root);
        System.out.println();
    }

    private void preOrderRecursive(BSTNode node) {
        if (node == null) return;

        System.out.print(node.val + " ");
        preOrderRecursive(node.left);
        preOrderRecursive(node.right);
    }

    public boolean search(int val) {
        return searchRecursive(root, val);
    }

    private boolean searchRecursive(BSTNode node, int val) {
        if (node == null) return false;

        if (node.val == val) return true;

        if (val < node.val) {
            return searchRecursive(node.left, val);
        } else {
            return searchRecursive(node.right, val);
        }
    }

    public int findMin() {
        if (root == null) {
            throw new IllegalStateException("Дерево пустое");
        }
        return findMinRecursive(root);
    }

    private int findMinRecursive(BSTNode node) {
        if (node.left == null) {
            return node.val;
        }
        return findMinRecursive(node.left);
    }

    public int findMax() {
        if (root == null) {
            throw new IllegalStateException("Дерево пустое");
        }
        return findMaxRecursive(root);
    }

    private int findMaxRecursive(BSTNode node) {
        if (node.right == null) {
            return node.val;
        }
        return findMaxRecursive(node.right);
    }

    public void displayTreeInfo() {
        System.out.println("Минимальный элемент: " + findMin());
        System.out.println("Максимальный элемент: " + findMax());
    }

    public static void main(String[] args) {
        Zadanie3 bst = new Zadanie3();

        int[] sequence1 = {50, 30, 70, 20, 40, 60, 80};
        System.out.println("Построение BST из последовательности: ");
        for (int num : sequence1) System.out.print(num + " ");
        System.out.println();

        bst.buildBSTFromSequence(sequence1);

        bst.inOrder();
        bst.preOrder();

        bst.displayTreeInfo();

        System.out.println("\nПоиск элементов:");
        System.out.println("Поиск 40: " + bst.search(40));
        System.out.println("Поиск 90: " + bst.search(90));
        System.out.println("Поиск 20: " + bst.search(20));

        System.out.println("\n--- Вторая последовательность ---");
        Zadanie3 bst2 = new Zadanie3();
        int[] sequence2 = {8, 3, 10, 1, 6, 14, 4, 7, 13};
        bst2.buildBSTFromSequence(sequence2);
        bst2.inOrder();
        bst2.preOrder();
        bst2.displayTreeInfo();

        System.out.println("\n--- Третья последовательность (отсортированная) ---");
        Zadanie3 bst3 = new Zadanie3();
        int[] sequence3 = {1, 2, 3, 4, 5, 6, 7};
        bst3.buildBSTFromSequence(sequence3);
        bst3.inOrder();
        bst3.preOrder();
        bst3.displayTreeInfo();
    }
}