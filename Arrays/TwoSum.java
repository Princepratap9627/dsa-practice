import java.util.HashMap;
import java.util.Map;

/**
 * Finds indices of two numbers in an array that add up to a target sum in O(n) time.
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] { seen.get(complement), i };
            }
            seen.put(nums[i], i);
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] nums = { 2, 7, 11, 15 };
        int target = 9;
        int[] res = twoSum(nums, target);
        if (res.length == 2) {
            System.out.println("Indices: [" + res[0] + ", " + res[1] + "]");
        } else {
            System.out.println("No pair found");
        }
    }
}
