import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: N-Queens
 * Place n queens on an n x n chessboard so that no two queens attack each other
 * (no shared row, column, or diagonal). Return all distinct valid board configurations.
 *
 * Explanation:
 * Place one queen per row via backtracking. Maintain three boolean arrays for occupied
 * columns, main diagonals (row - col + n), and anti-diagonals (row + col) to verify
 * candidate squares in O(1) time before recursing to the next row.
 *
 * Time Complexity: O(n!) upper bound — pruned heavily by column and diagonal constraints.
 * Space Complexity: O(n^2) for board state and O(n) for tracking arrays and recursion stack.
 *
 * Sample Input:
 *   n = 4
 * Sample Output:
 *   2 solutions: [[".Q..", "...Q", "Q...", "..Q."], ["..Q.", "Q...", "...Q", ".Q.."]]
 */
public class NQueens {
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n];
        boolean[] diag2 = new boolean[2 * n];
        backtrack(0, n, board, cols, diag1, diag2, solutions);
        return solutions;
    }

    private static void backtrack(
            int row, int n, char[][] board,
            boolean[] cols, boolean[] diag1, boolean[] diag2,
            List<List<String>> solutions
    ) {
        if (row == n) {
            List<String> snapshot = new ArrayList<>(n);
            for (char[] r : board) {
                snapshot.add(new String(r));
            }
            solutions.add(snapshot);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2]) {
                continue;
            }
            board[row][col] = 'Q';
            cols[col] = diag1[d1] = diag2[d2] = true;
            backtrack(row + 1, n, board, cols, diag1, diag2, solutions);
            board[row][col] = '.';
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }

    public static void main(String[] args) {
        List<List<String>> sols4 = solveNQueens(4);
        assert sols4.size() == 2;
        assert solveNQueens(8).size() == 92;
        System.out.println("NQueens(4) -> " + sols4.size() + " solutions: " + sols4);
    }
}
