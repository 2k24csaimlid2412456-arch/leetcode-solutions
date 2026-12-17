class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            // Extend existing arithmetic subarray by 1 via replacement if possible
            ans = Math.max(ans, Math.min(n, left[i] + 1));
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        ans = Math.max(ans, Math.min(n, right[n - 2] + 1));

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, Math.min(n, right[i] + 1));
        }

        // Replace nums[i] to bridge left[i - 1] and right[i + 1]
        for (int i = 1; i < n - 1; i++) {
            int span = nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                int d = span / 2;
                int l = (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int r = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, l + 1 + r);
            }
        }

        return ans;
    }
}
