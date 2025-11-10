import java.util.*;

public class DictionaryHashing {
    
    private HashMap<String, String> dictionary = new HashMap<>();

    // Add or update a word-definition pair
    public void addWord(String word, String definition) {
        word = word.toLowerCase();
        dictionary.put(word, definition);
        System.out.println("✅ Word added/updated successfully!");
    }

    // Get definition of a word
    public void getDefinition(String word) {
        word = word.toLowerCase();
        if (dictionary.containsKey(word)) {
            System.out.println("Meaning of '" + word + "': " + dictionary.get(word));
        } else {
            System.out.println("❌ Word not found in dictionary!");
        }
    }

    // Remove a word
    public void removeWord(String word) {
        word = word.toLowerCase();
       dictionary.remove(word.toLowerCase());
    }

    // Display all words and definitions
    public void displayAll() {
        if (dictionary.isEmpty()) {
            System.out.println("Dictionary is empty!");
            return;
        }

        System.out.println("\n=== DICTIONARY CONTENTS ===");
        dictionary.forEach((word, meaning) -> 
            System.out.println("🔹 " + word + " -> " + meaning)
        );
        System.out.println("Total words: " + dictionary.size());
    }

    public static void main(String[] args) {
        DictionaryHashing dict = new DictionaryHashing();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== DICTIONARY MENU =====");
            System.out.println("1. Add Word");
            System.out.println("2. Get Definition");
            System.out.println("3. Remove Word");
            System.out.println("4. Display All Words");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter word: ");
                    String addWord = sc.nextLine();

                    System.out.print("Enter definition: ");
                    String meaning = sc.nextLine();

                    dict.addWord(addWord, meaning);
                    break;

                case "2":
                    System.out.print("Enter word to search: ");
                    String searchWord = sc.nextLine();
                    dict.getDefinition(searchWord);
                    break;

                case "3":
                    System.out.print("Enter word to remove: ");
                    String removeWord = sc.nextLine();
                    dict.removeWord(removeWord);
                    break;

                case "4":
                    dict.displayAll();
                    break;

                case "5":
                    System.out.println("✅ Exiting... Goodbye! 👋");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
                    break;
            }
        }
    }
}
