import java.util.*;

public class SimpleAVL {

    static class Node {
        int k, h;
        Node l, r;
        Node(int k) {
            this.k = k;
            l = r = null;
            h = 1;
        }
    }

    static Node root = null;

    static int findMin(Node root) {
        Node curr = root;
        while (curr.l != null)
            curr = curr.l;
        return curr.k;
    }

    static int getBalance(Node node) {
        if (node == null) return 0;
        int lh = (node.l != null) ? node.l.h : 0;
        int rh = (node.r != null) ? node.r.h : 0;
        return lh - rh;
    }

    static Node rightRotate(Node y) {
        Node x = y.l;
        Node t2 = x.r;

        x.r = y;
        y.l = t2;

        y.h = Math.max((y.l != null ? y.l.h : 0), (y.r != null ? y.r.h : 0)) + 1;
        x.h = Math.max((x.l != null ? x.l.h : 0), (x.r != null ? x.r.h : 0)) + 1;

        return x;
    }

    static Node leftRotate(Node x) {
        Node y = x.r;
        Node t2 = y.l;

        y.l = x;
        x.r = t2;

        x.h = Math.max((x.l != null ? x.l.h : 0), (x.r != null ? x.r.h : 0)) + 1;
        y.h = Math.max((y.l != null ? y.l.h : 0), (y.r != null ? y.r.h : 0)) + 1;

        return y;
    }

    static Node insertRec(Node node, int k) {
        if (node == null)
            return new Node(k);

        if (k < node.k)
            node.l = insertRec(node.l, k);
        else if (k > node.k)
            node.r = insertRec(node.r, k);
        else
            return node; // duplicate not allowed

        node.h = Math.max((node.l != null ? node.l.h : 0),
                          (node.r != null ? node.r.h : 0)) + 1;

        int bal = getBalance(node);

        // LL
        if (bal > 1 && k < node.l.k)
            return rightRotate(node);
        // RR
        if (bal < -1 && k > node.r.k)
            return leftRotate(node);
        // LR
        if (bal > 1 && k > node.l.k) {
            node.l = leftRotate(node.l);
            return rightRotate(node);
        }
        // RL
        if (bal < -1 && k < node.r.k) {
            node.r = rightRotate(node.r);
            return leftRotate(node);
        }

        return node;
    }

    static Node deleteRec(Node node, int k) {
        if (node == null)
            return null;

        if (k < node.k)
            node.l = deleteRec(node.l, k);
        else if (k > node.k)
            node.r = deleteRec(node.r, k);
        else {
            if (node.l == null)
                return node.r;
            else if (node.r == null)
                return node.l;
            else {
                node.k = findMin(node.r);
                node.r = deleteRec(node.r, node.k);
            }
        }

        node.h = Math.max((node.l != null ? node.l.h : 0),
                          (node.r != null ? node.r.h : 0)) + 1;

        int bal = getBalance(node);

        // LL
        if (bal > 1 && getBalance(node.l) >= 0)
            return rightRotate(node);
        // LR
        if (bal > 1 && getBalance(node.l) < 0) {
            node.l = leftRotate(node.l);
            return rightRotate(node);
        }
        // RR
        if (bal < -1 && getBalance(node.r) <= 0)
            return leftRotate(node);
        // RL
        if (bal < -1 && getBalance(node.r) > 0) {
            node.r = rightRotate(node.r);
            return leftRotate(node);
        }

        return node;
    }

    static void inorder(Node root) {
        if (root != null) {
            inorder(root.l);
            System.out.print(root.k + " ");
            inorder(root.r);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- AVL Tree Menu ---");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display (Inorder)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int val = sc.nextInt();
                    root = insertRec(root, val);
                    System.out.println("Inserted " + val);
                    break;

                case 2:
                    System.out.print("Enter value to delete: ");
                    int del = sc.nextInt();
                    root = deleteRec(root, del);
                    System.out.println("Deleted " + del);
                    break;

                case 3:
                    System.out.print("Inorder traversal: ");
                    inorder(root);
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}