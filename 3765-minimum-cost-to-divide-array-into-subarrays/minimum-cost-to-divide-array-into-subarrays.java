import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        
        // Prefix sums for nums and cost (1-indexed for convenience)
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];
        
        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }
        
        // dp[i] = minimum cost to partition the subarray nums[i...n-1]
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0; // Base case: 0 cost when no elements remain
        
        // Fill DP table backwards from n - 1 down to 0
        for (int l = n - 1; l >= 0; l--) {
            // Try ending the current subarray at every possible index r >= l
            for (int r = l; r < n; r++) {
                long currentSubarrayCost = preNums[r + 1] * (preCost[r + 1] - preCost[l]);
                long kShiftPenalty = (long) k * (preCost[n] - preCost[l]);
                
                long total = currentSubarrayCost + kShiftPenalty + dp[r + 1];
                dp[l] = Math.min(dp[l], total);
            }
        }
        
        return dp[0];
    }
}
