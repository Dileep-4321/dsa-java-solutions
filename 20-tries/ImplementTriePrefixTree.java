/**
 * Problem: Implement Trie (Prefix Tree)
 * Difficulty: Medium
 * Implement a prefix tree supporting insert(word), search(word), and startsWith(prefix)
 * for lowercase English words.
 *
 * Approach: 26-Way TrieNode Tree
 * Explanation:
 * Each TrieNode holds a 26-element child array indexed by (ch - 'a') and an isEndOfWord
 * boolean flag. Insertion and lookup follow one character per level in time proportional
 * strictly to key length, independent of total words stored.
 *
 * Time Complexity: O(L) for insert, search, and startsWith (L = word/prefix length).
 * Space Complexity: O(N * L) worst case across N inserted words.
 * Edge Cases: Prefix that is not a complete word, empty prefix, duplicate inserts.
 *
 * Sample Input:
 *   insert("apple"), search("apple") -> true, search("app") -> false, startsWith("app") -> true
 * Sample Output:
 *   true, false, true
 */
public class ImplementTriePrefixTree {
    static class TrieNode {
        final TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        TrieNode node = walk(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    private TrieNode walk(String s) {
        TrieNode curr = root;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return null;
            }
            curr = curr.children[idx];
        }
        return curr;
    }

    public static void main(String[] args) {
        ImplementTriePrefixTree trie = new ImplementTriePrefixTree();
        trie.insert("apple");
        assert trie.search("apple");
        assert !trie.search("app");
        assert trie.startsWith("app");
        trie.insert("app");
        assert trie.search("app");
        System.out.println("ImplementTriePrefixTree -> verified");
    }
}
