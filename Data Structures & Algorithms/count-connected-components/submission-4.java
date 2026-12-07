/*
    Build graph from edges
    for each edge
        if visited, skip
        else, increment result
        perform dfs to visit all neighbors
*/

class Solution {
    public int countComponents(int n, int[][] edges) {
        var result = 0;

        final var graph = buildGraph(edges);
        final var visited = new boolean[n];
        for (var node = 0; node < n; node++) {
            if (visited[node]) {
                continue;
            }

            result += 1;
            dfs(node, visited, graph);
        }

        return result;
    }

    private void dfs(int node, boolean[] visited, Map<Integer, List<Integer>> graph) {
        visited[node] = true;

        for (var nei : graph.getOrDefault(node, List.of())) {
            if (!visited[nei]) {
                dfs(nei, visited, graph);
            }
        }
    }

    private Map<Integer, List<Integer>> buildGraph(final int[][] edges) {
        final var result = new HashMap<Integer, List<Integer>>();
        for (var edge : edges) {
            result.computeIfAbsent(edge[0], k -> new ArrayList<Integer>()).add(edge[1]);
            result.computeIfAbsent(edge[1], k -> new ArrayList<Integer>()).add(edge[0]);
        }
        return result;
    }
}
