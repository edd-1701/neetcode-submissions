/*

    compute the sum of the array
    if it is odd, short circuit to return false, we can't evenly divide

    make target = sum / 2;

    Now, If I can generate target from any combination,
    the rest of the list must equal the other half

*/

class Solution {
    private Boolean[][] memo;

    public boolean canPartition(int[] nums) {
        var sum = 0;
        for (var num : nums) {
            sum += num;
        }

        if (sum % 2 != 0) {
            return false;
        }

        final var target = sum / 2;
        memo = new Boolean[nums.length][target+1];

        return helper(0, target, nums);
    }

    private boolean helper(int i, int target, int[] nums) {
        if (target == 0) {
            return true;
        } else if (i == nums.length) {
            return target == 0;
        }

        if (memo[i][target] != null) {
            return memo[i][target];
        }

        final var curr = nums[i];

        // options, use or skip
        var useResult = false;
        if (curr <= target) {
            useResult = helper(i + 1, target - curr, nums);
        }

        final var skipResult = helper(i + 1, target, nums);

        memo[i][target] = useResult || skipResult;
        return useResult || skipResult;
    }
}
