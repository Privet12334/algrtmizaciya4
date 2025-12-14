class FullTreeNode {
    int val;
    FullTreeNode left;
    FullTreeNode right;

    FullTreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class Zadanie2 {
    private FullTreeNode root;

    public Zadanie2() {
        root = null;
    }

    public void buildFullBinaryTree() {
        root = new FullTreeNode(1);

        root.left = new FullTreeNode(2);
        root.right = new FullTreeNode(3);

        root.left.left = new FullTreeNode(4);
        root.left.right = new FullTreeNode(5);

        root.right.left = new FullTreeNode(6);
        root.right.right = new FullTreeNode(7);

        root.left.left.left = new FullTreeNode(8);
        root.left.left.right = new FullTreeNode(9);
    }

    public boolean isFull() {
        return isFullRecursive(root);
    }

    private boolean isFullRecursive(FullTreeNode node) {
        if (node == null) return true;

        if (node.left == null && node.right == null) return true;

        if (node.left != null && node.right != null) {
            return isFullRecursive(node.left) && isFullRecursive(node.right);
        }

        return false;
    }

    public void preOrder() {
        System.out.print("PreOrder: ");
        preOrderRecursive(root);
        System.out.println();
    }

    private void preOrderRecursive(FullTreeNode node) {
        if (node == null) return;

        System.out.print(node.val + " ");
        preOrderRecursive(node.left);
        preOrderRecursive(node.right);
    }

    public void printTreeInfo() {
        System.out.println("Дерево является полным бинарным деревом: " + isFull());
    }

    public void createNonFullTreeExample() {
        root = new FullTreeNode(1);
        root.left = new FullTreeNode(2);
        root.right = new FullTreeNode(3);
        root.left.left = new FullTreeNode(4);
    }

    public static void main(String[] args) {
        Zadanie2 fullTree = new Zadanie2();

        System.out.println("Полное бинарное дерево (минимальная высота 3):");
        fullTree.buildFullBinaryTree();
        fullTree.preOrder();
        fullTree.printTreeInfo();

        System.out.println("\nПример неполного дерева:");
        Zadanie2 nonFullTree = new Zadanie2();
        nonFullTree.createNonFullTreeExample();
        nonFullTree.preOrder();
        nonFullTree.printTreeInfo();

        System.out.println("\n--- Проверка различных случаев ---");

        Zadanie2 test1 = new Zadanie2();
        test1.root = new FullTreeNode(1);
        System.out.println("Один узел: " + test1.isFull());

        Zadanie2 test2 = new Zadanie2();
        test2.root = new FullTreeNode(1);
        test2.root.left = new FullTreeNode(2);
        test2.root.right = new FullTreeNode(3);
        System.out.println("Три узла (полное): " + test2.isFull());

        Zadanie2 test3 = new Zadanie2();
        test3.root = new FullTreeNode(1);
        test3.root.left = new FullTreeNode(2);
        System.out.println("Два узла (не полное): " + test3.isFull());
    }
}