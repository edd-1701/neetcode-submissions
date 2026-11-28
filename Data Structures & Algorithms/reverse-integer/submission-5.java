class Solution {
    public int reverse(int x) {

        final var multiplier = x < 0 ? -1 : 1;

        if (multiplier == -1) {
            x *= multiplier;
        }

        var result = 0L;
        while (x > 0) {
            final var digit = x % 10;
            result = (result * 10) + digit;

            if (result > Integer.MAX_VALUE) {
                return 0;
            }

            x /= 10;
        }

        return (int)(result * multiplier);
    }
}
