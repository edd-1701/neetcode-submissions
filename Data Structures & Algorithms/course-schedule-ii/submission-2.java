/**

- Build an adjacency list

- set up the dfs and soluton variables
  - result: int[numCourses], visited: int[numCourses]

- foreach course id 0...numCourses-1
  - perform a dfs
    - if there is a cycle, we can't create a valid order
    - once visited add to result
*/

class Solution {
    private final static int UNVISITED = 0;
    private final static int IN_PROGRESS = -1;
    private final static int VISITED = 1;

    private int result[];
    private int visited[];
    private int resultIndex = 0;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        result = new int[numCourses];
        visited = new int[numCourses];

        final var graph = getGraph(numCourses, prerequisites);

        for (var course = 0; course < numCourses; course++) {
            if (visited[course] == VISITED) {
                continue;
            }

            if (!canComplete(course, graph)) {
                return new int[0];
            }
        }

        return result;
    }

    private boolean canComplete(int course, Map<Integer, List<Integer>> graph) {
        if (visited[course] == IN_PROGRESS) {
            return false;
        }

        visited[course] = IN_PROGRESS;

        final var prereqs = graph.get(course);
        for (var nei : prereqs) {
            if (visited[nei] == VISITED) {
                continue;
            }

            if (!canComplete(nei, graph)) {
                return false;
            }
        }

        visited[course] = VISITED;
        result[resultIndex++] = course;
        return true;
    }

    private Map<Integer, List<Integer>> getGraph(int numCourses, int[][] prereqs) {
        final var result = new HashMap<Integer, List<Integer>>();

        for (var i = 0; i < numCourses; i++) {
            result.put(i, new ArrayList<Integer>());
        }

        for (var req : prereqs) {
            result.get(req[0]).add(req[1]);
        }

        return result;
    }
}
