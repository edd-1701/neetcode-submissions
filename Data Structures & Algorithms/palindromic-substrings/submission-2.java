class Solution {
    private String s;
    private int result = 0;

    public int countSubstrings(String s) {
        this.s = s;

        for (var i = 0; i < s.length(); i++) {
            helper(i, i);
            helper(i, i+1);
        }

        return result;
    }

    private void helper(int l, int r) {
        if (l < 0 || r == s.length() || s.charAt(l) != s.charAt(r)) {
            return;
        }

        result += 1;
        helper(l - 1, r + 1);

    }
}
