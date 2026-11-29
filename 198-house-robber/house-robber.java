
import java.util.Arrays;

class Solution {

    public int rob(int[] nums) {

        int n = nums.length;

        int[] dp = new int[n];

        Arrays.fill(dp, -1);

        return solve(nums, n - 1, dp);
    }

    public int solve(int[] nums, int i, int[] dp) {

        // Base case
        if (i < 0) {
            return 0;
        }

        // Check if already calculated
        if (dp[i] != -1) {
            return dp[i];
        }

        // Rob current house
        int rob = nums[i] + solve(nums, i - 2, dp);

        // Skip current house
        int skip = solve(nums, i - 1, dp);

        // Store the answer
        dp[i] = Math.max(rob, skip);

        return dp[i];
    }
}
