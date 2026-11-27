import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Problem: Course Schedule (Cycle Detection via Kahn's Topological Sort)
 * Difficulty: Medium
 * Given numCourses (0..numCourses-1) and prerequisite pairs [course, prereq], return true
 * if it is possible to complete all courses (i.e., the directed dependency graph is a DAG).
 *
 * Approach: Kahn's Algorithm (BFS Indegree Peeling)
 * Explanation:
 * Build an adjacency list and indegree array. Enqueue every vertex with indegree 0.
 * Repeatedly dequeue a course, decrement indegrees of its dependents, and enqueue any
 * reaching 0. All courses can be finished iff processedCount == numCourses.
 *
 * Time Complexity: O(V + E).
 * Space Complexity: O(V + E).
 * Edge Cases: No prerequisites (true), self-loop [0, 0] (false), 2-node cycle (false).
 *
 * Sample Input:
 *   numCourses = 4, prereqs = [[1,0],[2,0],[3,1],[3,2]] -> true; [[1,0],[0,1]] -> false
 * Sample Output:
 *   true, false
 */
public class CourseScheduleTopologicalSort {
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : prerequisites) {
            adj.get(edge[1]).add(edge[0]);
            indegree[edge[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        int processed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            processed++;
            for (int next : adj.get(course)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return processed == numCourses;
    }

    public static void main(String[] args) {
        assert canFinish(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        assert !canFinish(2, new int[][]{{1, 0}, {0, 1}});
        assert canFinish(3, new int[][]{});
        System.out.println("CourseScheduleTopologicalSort -> verified");
    }
}
