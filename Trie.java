import java.util.*;

public class Trie {

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    // STEP 1: INSERT
    public void insert(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            if (!current.children.containsKey(ch)) {
                current.children.put(ch, new TrieNode());
            }
            current = current.children.get(ch);
        }

        current.isEndOfWord = true;
        current.frequency++;
    }

    // STEP 2: PREFIX SEARCH
    public TrieNode searchPrefix(String prefix) {
        TrieNode current = root;

        for (char ch : prefix.toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return null;
            }
            current = current.children.get(ch);
        }

        return current;
    }

    // STEP 3: DFS COLLECT WORDS
    private void collectWords(TrieNode node, String prefix, List<String> result) {
        if (node.isEndOfWord) {
            result.add(prefix);
        }

        for (char ch : node.children.keySet()) {
            collectWords(node.children.get(ch), prefix + ch, result);
        }
    }

    // STEP 4: FREQUENCY LOOKUP (THIS WAS MISSING / MISPLACED)
    private int getFrequency(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            current = current.children.get(ch);
        }

        return current.frequency;
    }

    // STEP 5: AUTOCOMPLETE (ONLY ONE VERSION!)
    public List<String> getSuggestions(String prefix) {
        TrieNode node = searchPrefix(prefix);

        if (node == null) {
            return new ArrayList<>();
        }

        List<String> words = new ArrayList<>();
        collectWords(node, prefix, words);

        PriorityQueue<String> pq = new PriorityQueue<>(
            (a, b) -> getFrequency(b) - getFrequency(a)
        );

        pq.addAll(words);

        List<String> result = new ArrayList<>();
        int k = 5;

        while (!pq.isEmpty() && k-- > 0) {
            result.add(pq.poll());
        }

        return result;
    }
}
