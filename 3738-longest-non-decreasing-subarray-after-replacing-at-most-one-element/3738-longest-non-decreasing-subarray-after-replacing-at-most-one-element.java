class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
            maxLen = Math.max(maxLen, left[i]);
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                maxLen = Math.max(maxLen, 1 + right[1]);
            } else if (i == n - 1) {
                maxLen = Math.max(maxLen, left[n - 2] + 1);
            } else if (nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            } else {
                maxLen = Math.max(maxLen, Math.max(left[i - 1], right[i + 1]) + 1);
            }
        }

        return maxLen;
    }
}
