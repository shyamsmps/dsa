package algo.trees_and_graphs;

import java.util.*;

/*
You are given a graph with n nodes, where each node has an integer value from 0 to n - 1.
The graph is represent by an adjacency list, where each node i is mapped to a list of nodes that have a directed edge from node i to them. Write a function to calculate the indegree of each node in the graph.
Example
Input:
adjList = {
        0: [1, 3],
        1: [2],
        2: [],
        3: [1, 4, 5],
        4: [5],
        5: []
    }
n = 5
Output:
[0, 1, 2, 1, 1]
 */
public class Graph_topological_sort_kahn_algo {

    static void main() {
        List<Map<Integer, List<Integer>>> inputs = new ArrayList<>();
        List<List<Integer>> outputs = new ArrayList<>();

        inputs.add(Map.of(
                0, List.of(1,3),
                1, List.of(2),
                2,  List.of(),
                3, List.of(1,4,5),
                4, List.of(5),
                5, List.of()
        ));
        outputs.add(List.of(0, 3, 1, 4, 2, 5));

        for (int i=0; i<inputs.size(); i++) {
            Map<Integer, List<Integer>> input = inputs.get(i);
            List<Integer> output = topologicalSort(input, input.size());
            System.out.println("pass: " + output.equals(outputs.get(i)) +
                    " expected output: " + outputs.get(i) +
                    " actual output: " + output);
        }
    }


    public static List<Integer> topologicalSort(Map<Integer, List<Integer>> adjList, int n) {
        List<Integer> result = new ArrayList<>();

        // ℹ️create in-degree, i.e. count of nodes directed to you
        // since the nodes are unique and are from 0 to n-1, array would suffice, else maybe a dictionary
        int[] inDegree = new int[n];
        adjList.values().forEach(value ->
                value.forEach(node ->
                        inDegree[node]++
                ));

        Queue<Integer> q = new ArrayDeque<>();
        // push nodes with no incoming edges into the que to start with
        for (int i=0; i<n; i++) {
            if (inDegree[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);
            adjList.getOrDefault(node, new ArrayList<>()).forEach(target -> {
                inDegree[target]--;
                if (inDegree[target] == 0) {
                    q.offer(target);
                }
            });
        }

        return result;
    }
}
