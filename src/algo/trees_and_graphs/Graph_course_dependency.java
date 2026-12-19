package algo.trees_and_graphs;

import java.util.*;

/*
You have to take a total of numCourses courses, which are labeled from 0 to numCourses - 1.
You are given a list of prerequisites pairs,
where prerequisites[i] = [a, b] indicates that you must complete course b before course a.

Given the total number of courses and a list of prerequisite pairs,
write a function to determine if it is possible to finish all courses.

Example 1:
Input:
numCourses = 3
prerequisites = [[1, 0], [2, 1]]
Output: true
Explanation: You can take courses in the following order: 0, 1, 2.

Example 2:
Input:
numCourses = 3
prerequisites = [[1, 0], [0, 1], [1, 2]]
Output: false
Explanation: It is impossible to finish all courses,
as you must finish course 1 before course 0 and course 0 before course 1.
 */
public class Graph_course_dependency {

    static void main() {
        int[][][] inputs = {
                {{1,0},{2,1},{3,1},{2,3}},
                {{0,1}},
                {{1,0},{2,1},{3,2},{4,3},{1,4}}
        };
        int[] numCoursesInputs = {
                4, 2, 5
        };

        boolean[] outputs = {
                true, true, false
        };

        for (int i=0; i<inputs.length; i++) {
            int[][] prerequisites = inputs[i];
            int numCourses = numCoursesInputs[i];
            boolean expectedOutput = outputs[i];
            boolean output = canFinish(numCourses, prerequisites);
            System.out.println("pass: " + (output == expectedOutput) +
                    " expected output: " + expectedOutput +
                    " actual output: " + output);
        }
    }

    public static boolean canFinish(int numCourses, int[][] prerequisites) {

        int visited = 0;

        int[] inDegree = new int[numCourses];
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        for (int[] entry : prerequisites) {
            adjMap.computeIfAbsent(entry[1], v -> new ArrayList<>()).add(entry[0]);
            inDegree[entry[0]]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int i=0; i<numCourses; i++) {
            if (inDegree[i] == 0) q.offer(i);
        }
        if (q.isEmpty()) return false;

        while (!q.isEmpty()) {
            int node = q.poll();
            visited++;
            adjMap.getOrDefault(node, new ArrayList<>()).forEach(target -> {
                inDegree[target]--;
                if (inDegree[target] == 0) {
                    q.offer(target);
                }
            });

        }
        return visited == numCourses;
    }

}
