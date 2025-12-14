class BalancedTreeNode {
    int val;
    BalancedTreeNode left;
    BalancedTreeNode right;

    BalancedTreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class Zadanie4 {
    private BalancedTreeNode root;

    public Zadanie4() {
        root = null;
    }

    public void buildBalancedTreeFromSortedArray(int[] sortedArray) {
        root = buildBalancedTree(sortedArray, 0, sortedArray.length - 1);
    }

    private BalancedTreeNode buildBalancedTree(int[] array, int start, int end) {
        if (start > end) {
            return null;
        }

        int mid = start + (end - start) / 2;

        BalancedTreeNode node = new BalancedTreeNode(array[mid]);

        node.left = buildBalancedTree(array, start, mid - 1);
        node.right = buildBalancedTree(array, mid + 1, end);

        return node;
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(BalancedTreeNode node) {
        if (node == null) return 0;

        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public boolean isBalanced() {
        return checkBalance(root);
    }

    private boolean checkBalance(BalancedTreeNode node) {
        if (node == null) return true;

        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return false;
        }

        return checkBalance(node.left) && checkBalance(node.right);
    }

    public void inOrder() {
        System.out.print("InOrder: ");
        inOrderRecursive(root);
        System.out.println();
    }

    private void inOrderRecursive(BalancedTreeNode node) {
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

    private void preOrderRecursive(BalancedTreeNode node) {
        if (node == null) return;

        System.out.print(node.val + " ");
        preOrderRecursive(node.left);
        preOrderRecursive(node.right);
    }

    public void levelOrder() {
        System.out.print("LevelOrder: ");
        if (root == null) return;

        java.util.Queue<BalancedTreeNode> queue = new java.util.LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            BalancedTreeNode current = queue.poll();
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

    public void displayTreeInfo() {
        System.out.println("Высота дерева: " + height());
        System.out.println("Дерево сбалансировано: " + isBalanced());
    }

    public static void main(String[] args) {
        Zadanie4 balancedTree = new Zadanie4();

        int[] sortedArray1 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println("Построение сбалансированного дерева из отсортированного массива:");
        for (int num : sortedArray1) System.out.print(num + " ");
        System.out.println();

        balancedTree.buildBalancedTreeFromSortedArray(sortedArray1);

        balancedTree.inOrder();
        balancedTree.preOrder();
        balancedTree.levelOrder();
        balancedTree.displayTreeInfo();

        System.out.println("\n--- Второй пример ---");
        Zadanie4 balancedTree2 = new Zadanie4();
        int[] sortedArray2 = {10, 20, 30, 40, 50, 60, 70};
        balancedTree2.buildBalancedTreeFromSortedArray(sortedArray2);
        balancedTree2.inOrder();
        balancedTree2.preOrder();
        balancedTree2.levelOrder();
        balancedTree2.displayTreeInfo();

        System.out.println("\n--- Третий пример (четное количество элементов) ---");
        Zadanie4 balancedTree3 = new Zadanie4();
        int[] sortedArray3 = {5, 10, 15, 20, 25, 30};
        balancedTree3.buildBalancedTreeFromSortedArray(sortedArray3);
        balancedTree3.inOrder();
        balancedTree3.preOrder();
        balancedTree3.levelOrder();
        balancedTree3.displayTreeInfo();

        System.out.println("\n--- Пример с одним элементом ---");
        Zadanie4 balancedTree4 = new Zadanie4();
        int[] sortedArray4 = {42};
        balancedTree4.buildBalancedTreeFromSortedArray(sortedArray4);
        balancedTree4.inOrder();
        balancedTree4.preOrder();
        balancedTree4.displayTreeInfo();

        System.out.println("\n--- Пример с двумя элементами ---");
        Zadanie4 balancedTree5 = new Zadanie4();
        int[] sortedArray5 = {10, 20};
        balancedTree5.buildBalancedTreeFromSortedArray(sortedArray5);
        balancedTree5.inOrder();
        balancedTree5.preOrder();
        balancedTree5.displayTreeInfo();
    }
}