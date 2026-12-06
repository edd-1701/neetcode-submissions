class Solution {
    private Integer[][] memo;
    private int[] prices;

    public int maxProfit(int[] prices) {
        this.prices = prices;
        memo = new Integer[prices.length][2];

        return helper(0, false);
    }

    private int helper(int i, boolean holding) {
        if (i >= prices.length) {
            return 0;
        }

        final var holdKey = holding ? 1 : 0;
        if (memo[i][holdKey] != null) {
            return memo[i][holdKey];
        }

        // Options

        // buy
        var buyProfit = Integer.MIN_VALUE;
        if (!holding) {
            buyProfit = helper(i + 1, true) - prices[i];
        }

        // hold (do nothing)
        final var doNothingHoldProfit = helper(i + 1, holding);

        // sell
        var sellProfit = Integer.MIN_VALUE;
        if (holding) {
            sellProfit = prices[i] + helper(i + 2, false);
        }

        // return the max profit of the options
        final var result =  Math.max(buyProfit, Math.max(doNothingHoldProfit, sellProfit));
        memo[i][holdKey] = result;
        return result;
    }
}
