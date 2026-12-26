/**

    BFS
    maintain a queue with 3 items (row, col, elev)
*/

class Solution {
    private final static int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int swimInWater(int[][] grid) {
        final var LEN = grid.length;
        final var visited = new boolean[LEN][LEN];

        final var elevationHeap = new PriorityQueue<int[]>((a, b) -> a[2] - b[2]);
        elevationHeap.offer(new int[] {0, 0, grid[0][0]});
        visited[0][0] = true;

        var result = 0;
        while (!elevationHeap.isEmpty()) {
            final var curr = elevationHeap.poll();

            result = Math.max(result, curr[2]);
            if (curr[0] == LEN - 1 && curr[1] == LEN - 1) {
                return result;
            }

            for (var dir : DIRECTIONS) {
                final var r = curr[0] + dir[0];
                final var c = curr[1] + dir[1];

                if (r < 0 || r == LEN || c < 0 || c == LEN || visited[r][c]) {
                    continue;
                }

                elevationHeap.offer(new int[] {r, c, grid[r][c]});
                visited[r][c] = true;
            }
        }

        return result;
    }
}
