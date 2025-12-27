import java.util.*;

public class Main {

    public static void main(String[] args) {
        Trie trie = new Trie();

        // Sample dataset
        trie.insert("app");
        trie.insert("apple");
        trie.insert("application");
        trie.insert("apply");
        trie.insert("apt");
        trie.insert("banana");
        trie.insert("bat");
        trie.insert("batch");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter prefix (or type exit): ");
            String prefix = sc.nextLine();

            if (prefix.equalsIgnoreCase("exit")) {
                break;
            }

            List<String> suggestions = trie.getSuggestions(prefix);

            if (suggestions.isEmpty()) {
                System.out.println("No suggestions found.");
            } else {
                System.out.println("Suggestions:");
                for (String word : suggestions) {
                    System.out.println(word);
                }
            }
        }

        sc.close();
    }
}
