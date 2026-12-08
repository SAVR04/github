class Solution {
    int[][] dp;

    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        dp = new int[n][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return helper(nums, -1, 0);
    }

    public int helper(int[] nums, int prev, int curr) {
        if (curr == nums.length) return 0;
        if (dp[curr][prev + 1] != -1) return dp[curr][prev + 1];

        int take = 0;
        if (prev == -1 || nums[curr] > nums[prev]) {
            take = 1 + helper(nums, curr, curr + 1);
        }
        int nottake = helper(nums, prev, curr + 1);

        return dp[curr][prev + 1] = Math.max(take, nottake);
    }
}
