/*
    pacificVisited set[(int, int)]
    pacificReachable set[(int, int)]

    atlanticVisited set[(int, int)]
    atlanticReachable set[(int, int)]

    Iterate the borders
        Pacific: top row, left col
        Atlantic: bottom row, right col


        On each cell, perform a dfs to locate what can be reached
        recursively travel neighbors of equal or lesser elevation (since we're working backwards)


    create result variable
    return the intersection of both reachable vars

*/

class Solution {
    private final static int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private int ROWS;
    private int COLS;
    private int[][] heights;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        ROWS = heights.length;
        COLS = heights[0].length;
        this.heights = heights;

        final var pacificVisited = new boolean[ROWS][COLS];
        final var atlanticVisited = new boolean[ROWS][COLS];
        for (var col = 0; col < COLS; col++) {
            dfs(0, col, pacificVisited);
            dfs(ROWS - 1, col, atlanticVisited);
        }
        for (var row = 0; row < ROWS; row++) {
            dfs(row, 0, pacificVisited);
            dfs(row, COLS - 1, atlanticVisited);
        }

        final var result = new ArrayList<List<Integer>>();
        for (var r = 0; r < ROWS; r++) {
            for (var c = 0; c < COLS; c++) {
                if (pacificVisited[r][c] && atlanticVisited[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }

        return result;
    }

    private void dfs(int row, int col, boolean[][] visited) {
        if (visited[row][col]) {
            return;
        }

        visited[row][col] = true;

        final var elevation = heights[row][col];

        for (var dir : DIRECTIONS) {
            final var r = row + dir[0];
            final var c = col + dir[1];

            if (r < 0 || r == ROWS || c < 0 || c == COLS || visited[r][c] || elevation > heights[r][c]) {
                continue;
            }

            dfs(r, c, visited);
        }
    }
}
