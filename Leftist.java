
import java.util.*;

class LeftistTree {
    class Node {
        int key, dist;
        Node left, right;
        Node(int key) { this.key = key; this.dist = 0; }
    }
    
    private Node root;

    public static void main(String[] args) {
        LeftistTree tree = new LeftistTree();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n1.Insert 2.Search 3.Delete 4.Display 5.Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1 : {
                    System.out.print("Enter value: ");
                    tree.insert(sc.nextInt());
                    break;
                }
                case 2 : {
                    System.out.print("Enter value to search: ");
                    System.out.println(tree.search(sc.nextInt()) ? "Found" : "Not found");
                    break;
                }
                case 3 :{
                    System.out.print("Enter value to delete: ");
                    tree.delete(sc.nextInt());
                    break;
                }
                case 4 : tree.display();break;
                case 5 : { sc.close(); return; }
                default :System.out.println("Invalid!");
            }
        }
    }

    // Insert
    public void insert(int key) {
        Node newNode = new Node(key);
        root = merge(root, newNode);
        System.out.println("Inserted: " + key);
    }

    // Merge two leftist trees
    private Node merge(Node h1, Node h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;
        if (h1.key > h2.key) { Node temp = h1; h1 = h2; h2 = temp; }
        h1.right = merge(h1.right, h2);
        if (h1.left == null || h1.left.dist < h1.right.dist) {
            Node temp = h1.left; h1.left = h1.right; h1.right = temp;
        }
        h1.dist = (h1.right == null) ? 0 : h1.right.dist + 1;
        return h1;
    }

    // Search
    public boolean search(int key) {
        return search(root, key);
    }

    private boolean search(Node node, int key) {
        if (node == null) return false;
        if (node.key == key) return true;
        return search(node.left, key) || search(node.right, key);
    }

    // Delete specific element
    public void delete(int key) {
        if (!search(key)) {
            System.out.println("Key not found!");
            return;
        }
        root = delete(root, key);
        System.out.println("Deleted: " + key);
    }

    private Node delete(Node node, int key) {
        if (node == null) return null;
        if (node.key == key) return merge(node.left, node.right);
        node.left = delete(node.left, key);
        node.right = delete(node.right, key);
        return node;
    }

    // Display tree structure
    public void display() {
        if (root == null) {
            System.out.println("Tree is empty!");
            return;
        }
        System.out.println("Leftist Tree Structure:");
        printTree(root, "", true);
    }

    private void printTree(Node node, String prefix, boolean isLeft) {
        if (node != null) {
            System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.key + "(d:" + node.dist + ")");
            printTree(node.left, prefix + (isLeft ? "│   " : "    "), true);
            printTree(node.right, prefix + (isLeft ? "│   " : "    "), false);
        }
    }
}
