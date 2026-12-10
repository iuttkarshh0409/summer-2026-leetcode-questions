
class Solution {

    // Calculate GCD using Euclidean Algorithm
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Calculate LCM
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    // Count ugly numbers up to x
    private long count(long x, long a, long b, long c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        return x / a + x / b + x / c
             - x / ab - x / bc - x / ac
             + x / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2_000_000_000L;

        while (low <= high) {

            long mid = low + (high - low) / 2;

            long total = count(mid, a, b, c);

            if (total < n) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        return (int) low;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna