import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Problem: Word Search II (Trie + Grid Backtracking)
 * Difficulty: Hard
 * Given an m x n grid of characters and a list of target words, return all words present
 * in the board by moving horizontally or vertically without reusing the same cell in a word.
 *
 * Approach: Prefix Tree Pruning + In-Place DFS Backtracking
 * Explanation:
 * Insert all candidate words into a Trie storing the complete word at terminal nodes.
 * Run DFS from every board cell, immediately aborting branches whose prefix does not exist
 * in the Trie. Mark visited cells temporarily with '#' and clear node.word once matched to
 * prevent duplicate results.
 *
 * Time Complexity: O(M * N * 4 * 3^(L-1)) worst case, heavily pruned by the Trie.
 * Space Complexity: O(sum of word lengths) for the Trie + O(L) recursion stack.
 * Edge Cases: Empty words list, words sharing prefixes, no matches found.
 *
 * Sample Input:
 *   board = [['o','a','a','n'],['e','t','a','e'],['i','h','k','r'],['i','f','l','v']],
 *   words = ["oath", "pea", "eat", "rain"]
 * Sample Output:
 *   ["eat", "oath"]
 */
public class WordSearchTrie {
    static class TrieNode {
        final TrieNode[] next = new TrieNode[26];
        String word;
    }

    public static List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode curr = root;
            for (int i = 0; i < w.length(); i++) {
                int idx = w.charAt(i) - 'a';
                if (curr.next[idx] == null) curr.next[idx] = new TrieNode();
                curr = curr.next[idx];
            }
            curr.word = w;
        }

        List<String> found = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, found);
            }
        }
        Collections.sort(found);
        return found;
    }

    private static void dfs(char[][] board, int r, int c, TrieNode node, List<String> found) {
        char ch = board[r][c];
        if (ch == '#' || node.next[ch - 'a'] == null) {
            return;
        }
        TrieNode nextNode = node.next[ch - 'a'];
        if (nextNode.word != null) {
            found.add(nextNode.word);
            nextNode.word = null;
        }
        board[r][c] = '#';
        if (r > 0) dfs(board, r - 1, c, nextNode, found);
        if (c > 0) dfs(board, r, c - 1, nextNode, found);
        if (r + 1 < board.length) dfs(board, r + 1, c, nextNode, found);
        if (c + 1 < board[0].length) dfs(board, r, c + 1, nextNode, found);
        board[r][c] = ch;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'o', 'a', 'a', 'n'},
                {'e', 't', 'a', 'e'},
                {'i', 'h', 'k', 'r'},
                {'i', 'f', 'l', 'v'}
        };
        List<String> res = findWords(board, new String[]{"oath", "pea", "eat", "rain"});
        assert res.equals(List.of("eat", "oath"));
        System.out.println("WordSearchTrie -> " + res);
    }
}
