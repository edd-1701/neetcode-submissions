class Solution {
    public double myPow(double x, int n) {
        if (x == 0) {
            return 0;
        } else if (n == 0) {
            return 1;
        }

        final var result = helper(x, Math.abs((long) n));

        return n > 0 ? result : 1 / result;
    }

    private double helper(double base, long exp) {
        if (exp == 0) {
            return 1;
        }

        final var halvedResult = helper(base, exp / 2);

        var result = halvedResult * halvedResult;
        if (exp % 2 == 1) {
            result *= base;
        }

        return result;
    }
}
