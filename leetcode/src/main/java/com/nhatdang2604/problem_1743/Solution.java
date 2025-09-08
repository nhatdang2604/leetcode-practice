package com.nhatdang2604.problem_1743;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Solution {

    private int[] result;
    private int resultCursor = 0;

    public int[] restoreArray(int[][] adjacentPairs) {
        this.result = new int[adjacentPairs.length + 1];
        Map<Integer, List<Integer>> graph = buildGraph(adjacentPairs);
        Map<Integer, Boolean> visited = buildVisited(adjacentPairs);
        Integer root = findRoot(graph);
        
        dfs(root, graph, visited);

        return result;
    }

    private Map<Integer, List<Integer>> buildGraph(int[][] adjacentPairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] pair: adjacentPairs) {
            graph.putIfAbsent(pair[0], new ArrayList<>());
            graph.putIfAbsent(pair[1], new ArrayList<>());
            List<Integer> vertexes0 = graph.get(pair[0]);
            List<Integer> vertexes1 = graph.get(pair[1]);
            vertexes0.add(pair[1]);
            vertexes1.add(pair[0]);
            graph.put(pair[0], vertexes0);
            graph.put(pair[1], vertexes1);
        }

        return graph;
    }

    private Map<Integer, Boolean> buildVisited(int[][] adjacentPairs) {
        Map<Integer, Boolean> visited = new HashMap<>();
        for (int[] pair: adjacentPairs) {
            visited.putIfAbsent(pair[0], false);
            visited.putIfAbsent(pair[1], false);
        }

        return visited;
    }

    private Integer findRoot(Map<Integer, List<Integer>> graph) {
        for (Map.Entry<Integer, List<Integer>> entry: graph.entrySet()) {
            int vertexCount = entry.getValue().size();
            if (vertexCount == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    private void dfs(Integer root, Map<Integer, List<Integer>> graph, Map<Integer, Boolean> visited) {
        Stack<Integer> stack = new Stack<>();
        stack.push(root);

        // DFS until stack is empty
        while (!stack.isEmpty()) {

            int vertex = stack.pop();
            visited.put(vertex, true);
            addToResult(vertex);

            for (Integer adjVertex: graph.get(vertex)) {
                
                boolean isVisited = visited.get(adjVertex);
                if (isVisited) {
                    continue;
                }

                stack.push(adjVertex);
            }
        }
    }

    private void addToResult(int value) {
        result[resultCursor] = value;
        ++resultCursor;
    }
}