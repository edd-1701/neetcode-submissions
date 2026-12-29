class Solution {
    private String s;
    private String t;
    private Integer[][] memo;

    public int numDistinct(String s, String t) {
        this.s = s;
        this.t = t;
        memo = new Integer[s.length()][t.length()];
        return helper(0, 0);
    }

    private int helper(int p1, int p2) {
        if (p2 == t.length()) {
            return 1;
        } else if (p1 == s.length()) {
            return 0;
        }

        if (memo[p1][p2] != null) {
            return memo[p1][p2];
        }

        // if there is a match, advance both indexes
        var result = 0;
        if (s.charAt(p1) == t.charAt(p2)) {
            result += helper(p1 + 1, p2 + 1);
        }

        // advance s index only
        result += (helper(p1 + 1, p2));

        memo[p1][p2] = result;
        return result;
    }
}
