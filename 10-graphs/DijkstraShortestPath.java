import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Problem: Dijkstra's Single-Source Shortest Path
 * Given a weighted directed graph with non-negative edge weights and a source vertex,
 * compute the shortest distance from source to every vertex.
 *
 * Explanation:
 * Maintain a distance array initialized to infinity (0 for source) and a min-heap
 * PriorityQueue ordered by tentative distance. Repeatedly pop the closest unsettled
 * vertex, skip stale entries, and relax all outgoing edges.
 *
 * Time Complexity: O((V + E) log V) using a binary min-heap.
 * Space Complexity: O(V + E) for adjacency list, distance array, and priority queue.
 *
 * Sample Input:
 *   V = 4, edges = [(0->1, 4), (0->2, 1), (2->1, 2), (1->3, 1), (2->3, 5)], src = 0
 * Sample Output:
 *   [0, 3, 1, 4]
 */
public class DijkstraShortestPath {
    record Edge(int to, int weight) {}

    public static int[] shortestPaths(int v, List<List<Edge>> adj, int src) {
        int[] dist = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];
            if (d > dist[u]) {
                continue;
            }
            for (Edge edge : adj.get(u)) {
                int nd = d + edge.weight();
                if (nd < dist[edge.to()]) {
                    dist[edge.to()] = nd;
                    pq.offer(new int[]{edge.to(), nd});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int v = 4;
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        adj.get(0).add(new Edge(1, 4));
        adj.get(0).add(new Edge(2, 1));
        adj.get(2).add(new Edge(1, 2));
        adj.get(1).add(new Edge(3, 1));
        adj.get(2).add(new Edge(3, 5));

        int[] dist = shortestPaths(v, adj, 0);
        assert Arrays.equals(dist, new int[]{0, 3, 1, 4});
        System.out.println("DijkstraShortestPath from 0 -> " + Arrays.toString(dist));
    }
}
