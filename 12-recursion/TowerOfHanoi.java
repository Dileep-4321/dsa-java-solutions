import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Tower of Hanoi
 * Move n disks from source rod A to target rod C using auxiliary rod B, moving one disk
 * at a time and never placing a larger disk on top of a smaller disk.
 *
 * Explanation:
 * Recursively move the top n-1 disks from source to auxiliary, move the largest disk n
 * directly from source to target, then move the n-1 disks from auxiliary to target.
 * Total moves required is exactly 2^n - 1.
 *
 * Time Complexity: O(2^n) — recurrence T(n) = 2T(n-1) + 1.
 * Space Complexity: O(n) — recursion stack depth (plus O(2^n) if storing all move strings).
 *
 * Sample Input:
 *   n = 3, source = 'A', aux = 'B', target = 'C'
 * Sample Output:
 *   7 moves: [A->C, A->B, C->B, A->C, B->A, B->C, A->C]
 */
public class TowerOfHanoi {
    public static List<String> solve(int n, char source, char aux, char target) {
        List<String> moves = new ArrayList<>();
        moveDisks(n, source, aux, target, moves);
        return moves;
    }

    private static void moveDisks(int n, char source, char aux, char target, List<String> moves) {
        if (n == 0) {
            return;
        }
        moveDisks(n - 1, source, target, aux, moves);
        moves.add(source + "->" + target);
        moveDisks(n - 1, aux, source, target, moves);
    }

    public static void main(String[] args) {
        List<String> moves = solve(3, 'A', 'B', 'C');
        assert moves.size() == 7;
        assert moves.equals(List.of("A->C", "A->B", "C->B", "A->C", "B->A", "B->C", "A->C"));
        System.out.println("TowerOfHanoi(3) -> " + moves.size() + " moves: " + moves);
    }
}
