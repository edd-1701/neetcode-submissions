class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);

        final var dp = new int[coins.length + 1][amount + 1];
        for (var i = 0; i <= coins.length; i++) {
            dp[i][0] = 1;
        }

        for (var i = coins.length - 1; i >= 0; i--) {
            for (var amt = 0; amt <= amount; amt++) {
                if (amt < coins[i]) {
                    continue;
                }
                dp[i][amt] = dp[i + 1][amt];
                dp[i][amt] += dp[i][amt - coins[i]];
            }
        }

        return dp[0][amount];
    }
}
