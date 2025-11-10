import java.util.Scanner;

public class BinarySearch {

    // Tree node class (renamed from Node to TreeNode)
    class TreeNode {
        int value;
        TreeNode left, right;

        TreeNode(int val) {
            this.value = val;
        }
    }

    TreeNode root;

    // INSERT FUNCTION
    public void insert(int val) {
        root = insertRec(root, val);
    }

    private TreeNode insertRec(TreeNode root, int val) {
        if (root == null) 
            return new TreeNode(val);  // create new node

        if (val < root.value)
            root.left = insertRec(root.left, val);
        else
            root.right = insertRec(root.right, val);

        return root;
    }

    // SEARCH FUNCTION
    public boolean search(int val) {
        return searchRec(root, val);
    }

    private boolean searchRec(TreeNode root, int val) {
        if (root == null)
            return false;  // not found

        if (root.value == val)
            return true;  // found

        if (val < root.value)
            return searchRec(root.left, val);
        else
            return searchRec(root.right, val);
    }

    // DELETE FUNCTION
    public void deleteValue(int val) {
        root = deleteRec(root, val);
    }

    private TreeNode deleteRec(TreeNode root, int val) {
        if (root == null)
            return null;

        if (val < root.value)
            root.left = deleteRec(root.left, val);
        else if (val > root.value)
            root.right = deleteRec(root.right, val);
        else {
            // Case 1: No child
            if (root.left == null)
                return root.right;

            // Case 2: Only left child
            if (root.right == null)
                return root.left;

            // Case 3: Two children
            root.value = minValue(root.right);
            root.right = deleteRec(root.right, root.value);
        }
        return root;
    }

    // Find min value in right subtree
    private int minValue(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.value;
    }

    // DISPLAY FUNCTION (INORDER TRAVERSAL)
    public void display() {
        System.out.print("BST: ");
        displayRec(root);
        System.out.println();
    }

    private void displayRec(TreeNode root) {
        if (root != null) {
            displayRec(root.left);
            System.out.print(root.value + " ");
            displayRec(root.right);
        }
    }

    // MAIN — menu-driven
    public static void main(String[] args) {
        BinarySearch bst = new BinarySearch();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("4. Search");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    bst.insert(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter value to delete: ");
                    bst.deleteValue(sc.nextInt());
                    break;

                case 3:
                    bst.display();
                    break;

                case 4:
                    System.out.print("Enter value to search: ");
                    int val = sc.nextInt();
                    if (bst.search(val))
                        System.out.println(val + " found in tree.");
                    else
                        System.out.println(val + " NOT found in tree.");
                    break;

                case 5:
                    sc.close();
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
