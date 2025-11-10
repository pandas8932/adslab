import java.util.*;

public class kmp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Text: ");
        String text = sc.nextLine();
        System.out.print("Enter the Pattern: ");
        String pattern = sc.nextLine();

        kmpSearch(text, pattern);
        sc.close();
    }

    public static void kmpSearch(String text, String pattern) {
        int m = text.length(); 
        int n = pattern.length();

        // Step 1: Build LPS (Longest Prefix Suffix) array
        int[] lps = buildLPS(pattern);

        int i = 0; // pointer for text
        int j = 0; // pointer for pattern
        boolean found = false;

        // Step 2: Search through text
        while (i < m) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == n) { // full match found
                System.out.println("Pattern found at index " + (i - j));
                found = true;
                j = lps[j - 1]; // continue searching for next match
            } else if (i < m && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        if (!found) {
            System.out.println("Pattern not found");
        }
    }

    // Step 3: Build LPS Array
    public static int[] buildLPS(String pattern) {
        int n = pattern.length();
        int[] lps = new int[n];
        int len = 0; // length of previous longest prefix suffix
        int i = 1;

        while (i < n) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}
