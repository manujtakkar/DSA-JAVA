// Problem: https://leetcode.com/problems/running-sum-of-1d-array/
// Pattern: Prefix sum (in place)
// Idea: overwrite nums as we go; nums[i-1] already holds the running total up to i-1, so add it to nums[i]
// Time: O(n)   Space: O(1) extra (modifies the input array)
// Trade-off: destroys the original nums; use RunningSumOf1dArray.java if the caller still needs it
// Solved on my own? With explanation   Date: 2026-11-29
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }
}
