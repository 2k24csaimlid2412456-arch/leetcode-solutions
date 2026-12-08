class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate total sum using long to prevent overflow
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int resultIndex = 0;
        
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            long leftAvg = leftSum / (i + 1);
            // Avoid division by zero at the last index
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            long currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less (<) ensures we keep the smallest index on ties
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                resultIndex = i;
            }
        }
        
        return resultIndex;
    }
}
