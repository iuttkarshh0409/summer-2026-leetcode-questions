
import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store element and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Step 2: Perform replacement operations
        for (int[] op : operations) {

            int a = op[0];
            int b = op[1];

            // Get index of element a
            int index = map.get(a);

            // Replace element in array
            nums[index] = b;

            // Update HashMap
            map.remove(a);
            map.put(b, index);
        }

        return nums;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna