class Solution {
    private final static int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private char[][] board;
    private String word;
    private int ROWS;
    private int COLS;
    private boolean[][] visited;

    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        ROWS = board.length;
        COLS = board[0].length;
        visited = new boolean[ROWS][COLS];

        for (var r = 0; r < ROWS; r++) {
            for (var c = 0; c < COLS; c++) {
                if (board[r][c] == word.charAt(0) && dfs(r, c, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(int r, int c, int charIdx) {
        if (r < 0 || r == ROWS || c < 0 || c == COLS || visited[r][c]
            || board[r][c] != word.charAt(charIdx)) {
            return false;
        } else if (charIdx == word.length() - 1) {
            return board[r][c] == word.charAt(charIdx);
        }

        visited[r][c] = true;

        // call DFS in 4 directions
        for (final var dir : DIRECTIONS) {
            if (dfs(r + dir[0], c + dir[1], charIdx + 1)) {
                visited[r][c] = false;
                return true;
            }
        }

        visited[r][c] = false;
        return false;
    }
}
