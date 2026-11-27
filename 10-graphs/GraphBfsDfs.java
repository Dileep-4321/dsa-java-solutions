import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Problem: Graph Breadth-First Search (BFS) and Depth-First Search (DFS)
 * Given an undirected graph represented as an adjacency list with V vertices (0..V-1)
 * and a starting vertex, return the BFS and DFS traversal orders.
 *
 * Explanation:
 * BFS uses a FIFO queue to visit vertices in non-decreasing order of hop distance from
 * the source. DFS explores as deep as possible along each branch before backtracking.
 * Both mark vertices visited upon discovery to avoid infinite loops in cyclic graphs.
 *
 * Time Complexity: O(V + E) for both BFS and DFS.
 * Space Complexity: O(V) for visited array and queue/recursion stack.
 *
 * Sample Input:
 *   V = 5, edges = [(0,1), (0,2), (1,3), (2,4)], start = 0
 * Sample Output:
 *   BFS: [0, 1, 2, 3, 4]
 *   DFS: [0, 1, 3, 2, 4]
 */
public class GraphBfsDfs {
    public static List<Integer> bfs(int v, List<List<Integer>> adj, int start) {
        boolean[] visited = new boolean[v];
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : adj.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        return order;
    }

    public static List<Integer> dfs(int v, List<List<Integer>> adj, int start) {
        boolean[] visited = new boolean[v];
        List<Integer> order = new ArrayList<>();
        dfsHelper(start, adj, visited, order);
        return order;
    }

    private static void dfsHelper(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfsHelper(next, adj, visited, order);
            }
        }
    }

    public static void main(String[] args) {
        int v = 5;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 4}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        List<Integer> bfsOrder = bfs(v, adj, 0);
        List<Integer> dfsOrder = dfs(v, adj, 0);
        assert bfsOrder.equals(List.of(0, 1, 2, 3, 4));
        assert dfsOrder.equals(List.of(0, 1, 3, 2, 4));
        System.out.println("BFS=" + bfsOrder + ", DFS=" + dfsOrder);
    }
}
