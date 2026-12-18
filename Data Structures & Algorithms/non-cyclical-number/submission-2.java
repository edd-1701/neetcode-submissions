/**
    simulation solution:
    keep a set to store all visited numbers
    if a number is visited again I'll know I'm on a cycle and there is no answer
    if a number I visit equals 1 then I can return true

*/

class Solution {
    public boolean isHappy(int n) {
        final var seen = new HashSet<Integer>();

        while (seen.add(n)) {
            n = sumOfSquares(n);

            if (n == 1) {
                return true;
            }
        }
        
        return false;
    }


    private int sumOfSquares(int n) {
        var result = 0;

        while (n > 0) {
            final var num = n % 10;

            result += (num * num);
            n /= 10;
        }

        return result;
    }
}
