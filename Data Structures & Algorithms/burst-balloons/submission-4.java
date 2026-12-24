/*
    - Copy the array with padded borders [1, ...., 1]
    - create a memoization table
    - call a recursive function that takes in (int left, int right)

    for each value from left to right, simulate it as the last popped balloon,
        coins = nums[leftBorder-1] * nums[i] * nums[rightBorder+1]
        coins += helper(left, i - 1) + helper(i+1, right)
        result = Math.max(memo[l][r], coins)

    return memor[l][r]
*/

class Solution {
    private int[] nums;
    private Integer[][] memo;

    public int maxCoins(int[] nums) {
        final var LEN = nums.length + 2;

        this.nums = new int[LEN];
        this.nums[0] = 1;
        this.nums[LEN - 1] = 1;

        for (var i = 0; i < nums.length; i++) {
            this.nums[i + 1] = nums[i];
        }
        memo = new Integer[LEN][LEN];

        return helper(1, LEN - 2);
    }

    private int helper(int l, int r) {
        if (l > r) {
            return 0;
        }

        if (memo[l][r] != null) {
            return memo[l][r];
        }

        var result = 0;
        for (var i = l; i <= r; i++) {
            var coins = nums[l - 1] * nums[i] * nums[r + 1];
            coins += helper(l, i - 1) + helper(i + 1, r);
            result = Math.max(result, coins);
        }

        memo[l][r] = result;
        return result;
    }
}
