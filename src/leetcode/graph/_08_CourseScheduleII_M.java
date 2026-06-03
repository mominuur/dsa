package leetcode.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 210: Course Schedule II
 * <p>
 * Difficulty: Medium
 * <p>
 * <a href="https://leetcode.com/problems/course-schedule-ii/">Problem Link</a>
 * <p>
 * There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1.
 * You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai.
 * <p>
 * Return the ordering of courses you should take to finish all courses. If there are many valid answers, return any of them.
 * If it is impossible to finish all courses, return an empty array.
 */
public class _08_CourseScheduleII_M {

    /**
     * Finds a valid course schedule order using Topological Sort (Kahn's Algorithm).
     *
     * @param numCourses    The total number of courses.
     * @param prerequisites A 2D array where each element [a, b] means course b is a prerequisite for course a.
     * @return An array representing a valid course order, or an empty array if a cycle is detected.
     */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // Step 1: Build the graph and in-degree array.
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] prereq : prerequisites) {
            int course = prereq[0];
            int prerequisite = prereq[1];
            adj.get(prerequisite).add(course); // Edge: prerequisite -> course
            inDegree[course]++;
        }

        // Step 2: Initialize the queue with all nodes having an in-degree of 0.
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 3: Process the queue to perform the topological sort.
        int[] result = new int[numCourses];
        int coursesTaken = 0;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            result[coursesTaken++] = u;

            // For each neighbor, reduce its in-degree. If it becomes 0, add to queue.
            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        // Step 4: Check for cycles.
        // If we were able to take all courses, the graph is a DAG.
        if (coursesTaken == numCourses) {
            return result;
        }

        // Otherwise, a cycle exists, and it's impossible to finish all courses.
        return new int[0];
    }

    public static void main(String[] args) {
        _08_CourseScheduleII_M solution = new _08_CourseScheduleII_M();

        // Example 1: Valid schedule exists
        // 0 -> 1, 0 -> 2, 1 -> 3, 2 -> 3
        int numCourses1 = 4;
        int[][] prerequisites1 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        System.out.println("Course Order 1: " + Arrays.toString(solution.findOrder(numCourses1, prerequisites1)));
        // Expected: [0, 1, 2, 3] or [0, 2, 1, 3]

        // Example 2: Cycle detected
        // 0 -> 1, 1 -> 0
        int numCourses2 = 2;
        int[][] prerequisites2 = {{1, 0}, {0, 1}};
        System.out.println("Course Order 2: " + Arrays.toString(solution.findOrder(numCourses2, prerequisites2)));
        // Expected: []

        // Example 3: Single course
        int numCourses3 = 1;
        int[][] prerequisites3 = {};
        System.out.println("Course Order 3: " + Arrays.toString(solution.findOrder(numCourses3, prerequisites3)));
        // Expected: [0]
    }
}