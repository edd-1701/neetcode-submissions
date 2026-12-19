class Solution {
    private String s1;
    private String s2;
    private String s3;
    private Boolean memo[][];

    public boolean isInterleave(String s1, String s2, String s3) {
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
        memo = new Boolean[s1.length() + 1][s2.length() + 1];

        return helper(0, 0, 0);
    }

    private boolean helper(int p1, int p2, int p3) {
        if (memo[p1][p2] != null) {
            return memo[p1][p2];
        }

        // if reached end of s3, ensure s1 and s2 pointers are at the end
        if (p3 == s3.length()) {
            return p1 == s1.length() && p2 == s2.length();
        }

        final var charToMatch = s3.charAt(p3);

        final var s2InBounds = p2 < s2.length();

        var resultFromS1 =
            p1 < s1.length() && s1.charAt(p1) == charToMatch && helper(p1 + 1, p2, p3 + 1);

        var resultFromS2 =
            p2 < s2.length() && s2.charAt(p2) == charToMatch && helper(p1, p2 + 1, p3 + 1);


        memo[p1][p2] = resultFromS1 || resultFromS2;
        return resultFromS1 || resultFromS2;
    }
}
