
class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {

        int MAX = 50000;
        int[] freq = new int[MAX + 1];

        for (int num : nums) {
            freq[num]++;
        }

        long[] gcdCount = new long[MAX + 1];

        // Count pairs divisible by each number
        for (int i = MAX; i >= 1; i--) {
            long count = 0;

            for (int j = i; j <= MAX; j += i) {
                count += freq[j];
            }

            gcdCount[i] = count * (count - 1) / 2;

            // Remove pairs having a larger GCD
            for (int j = 2 * i; j <= MAX; j += i) {
                gcdCount[i] -= gcdCount[j];
            }
        }

        // Prefix sums of exact GCD pair counts
        for (int i = 1; i <= MAX; i++) {
            gcdCount[i] += gcdCount[i - 1];
        }

        int[] answer = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {
            long target = queries[q];

            int low = 1;
            int high = MAX;

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (gcdCount[mid] > target) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            answer[q] = low;
        }

        return answer;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna