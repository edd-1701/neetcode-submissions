class Solution {
    private String s;
    private Set<String> dict = new HashSet<>();
    private Boolean[] memo;

    public boolean wordBreak(String s, List<String> wordDict) {
        this.s = s;
        memo = new Boolean[s.length()];

        for (var w : wordDict) {
            dict.add(w);
        }

        return helper(0);
    }

    private boolean helper(int i) {
        if (i == s.length()) {
            return true;
        } else if (memo[i] != null) {
            return memo[i];
        }

        for (var j = i+1; j <= s.length(); j++) {
            final var currSubstr = s.substring(i, j);

            if (!dict.contains(currSubstr)) {
                continue;
            }

            if (helper(j)) {
                memo[i] = true;
                return true;
            }
        }

        memo[i] = false;
        return false;
    }
}
