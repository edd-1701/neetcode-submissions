/*
    Detect a cycle, and make sure all nodes are reachable from one node

    create an adj list

    visitedNodes = 0;
    visited = int[]

    hasCycle(int node):
        if node is in middle of visiting:
            cycle, return false

        set visited[node] = visiting

        check neighnors in adj list


    return visitedNodes == n
*/

class Solution {
    private int nodesSeen = 0;

    public boolean validTree(int n, int[][] edges) {

        final var graph = getGraph(edges);
        final var visited = new boolean[n];

        if (hasCycle(0, -1, graph, visited)) {
            return false;
        }

        return nodesSeen == n;

    }

    private boolean hasCycle(int node, int parent, Map<Integer, List<Integer>> graph, boolean[] visited) {
        if (visited[node]) {
            return true;
        }

        visited[node] = true;

        for (var nei : graph.getOrDefault(node, List.of())) {
            if (nei == parent) {
                continue;
            }

            if (hasCycle(nei, node, graph, visited)) {
                return false;
            }
        }

        nodesSeen += 1;
        return false;
    }

    private Map<Integer, List<Integer>> getGraph (int[][] edges) {
        final var result = new HashMap<Integer, List<Integer>>();
        for (var edge : edges) {
            result.computeIfAbsent(edge[0], k -> new ArrayList<Integer>()).add(edge[1]);
            result.computeIfAbsent(edge[1], k -> new ArrayList<Integer>()).add(edge[0]);

        }
        return result;
    }
}
