class Solution {
    private String str1;
    private String str2;
    private int[][] memo;

    public int minDistance(String word1, String word2) {
        str1 = word1;
        str2 = word2;
        memo = new int[str1.length()][str2.length()];

        for (var row : memo) {
            Arrays.fill(row, -1);
        }

        return helper(0, 0);
    }

    private int helper(int p1, int p2) {
        // if str1 is exhaused, remaining is insert (word2.len - p1) chars
        if (p1 == str1.length()) {
            return str2.length() - p2;
        }

        // if str2 is exhaused, remaining is delete (word1.len - p2) chars
        if (p2 == str2.length()) {
            return str1.length() - p1;
        }

        if (memo[p1][p2] != -1) {
            return memo[p1][p2];
        }

        var result = 0;
        // if chars match, advance recursion on both
        if (str1.charAt(p1) == str2.charAt(p2)) {
            result = helper(p1 + 1, p2 + 1);
        } else {
            // else if chars don't match, perform the three operations, and return themin
            // insert
            final var insertOp = helper(p1, p2 + 1);
            // delete
            final var deleteOp = helper(p1 + 1, p2);
            // replace
            final var replaceOp = helper(p1 + 1, p2 + 1);

            result = 1 + Math.min(insertOp, Math.min(deleteOp, replaceOp));
        }

        memo[p1][p2] = result;
        return result;
    }
}
