import java.util.*;

public class RedBlackTreeExample {
    public static void main(String[] args) {
        TreeMap<Integer, String> rbt = new TreeMap<>();
        rbt.put(10, "Ten");
        rbt.put(20, "Twenty");
        rbt.put(15, "Fifteen");
        rbt.put(5, "Five");
        rbt.put(1, "One");
        rbt.put(25, "Twenty-Five");
        System.out.println("Red-Black Tree Elements (Inorder):");
        inorderTraversal(rbt);
        int searchKey = 15;
        if (rbt.containsKey(searchKey)) {
            System.out.println("\nSearch: Key " + searchKey + " found with value: " + rbt.get(searchKey));
        } else {
            System.out.println("\nSearch: Key " + searchKey + " not found!");
        }
        System.out.println("\nDeleting key 20...");
        rbt.remove(20);
        System.out.println("After Deletion (Inorder Traversal):");
        inorderTraversal(rbt);
        System.out.println("\nSmallest Key: " + rbt.firstKey());
        System.out.println("Largest Key: " + rbt.lastKey());
    }

    public static void inorderTraversal(TreeMap<Integer, String> rbt) {
        for (Map.Entry<Integer, String> entry : rbt.entrySet()) {
            System.out.println(entry.getKey() + " ");
        }
    }
}