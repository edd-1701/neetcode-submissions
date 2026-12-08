class Solution {
    private Integer[][] memo;

    public int change(int amount, int[] coins) {
        memo = new Integer[coins.length][amount + 1];
        Arrays.sort(coins);

        return helper(0, amount, coins);
    }

    private int helper(int i, int remaining, int[] coins) {
        if (remaining == 0) {
            return 1;
        } else if (i >= coins.length) {
            return 0;
        }

        if (memo[i][remaining] != null) {
            return memo[i][remaining];
        }

        var distinctCount = 0;
        final var currCoin = coins[i];
        if (currCoin <= remaining) {
            distinctCount +=
                helper(i, remaining - currCoin, coins) + helper(i + 1, remaining, coins);
        }

        memo[i][remaining] = distinctCount;
        return distinctCount;
    }
}
