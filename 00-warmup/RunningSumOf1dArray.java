// Problem: https://leetcode.com/problems/running-sum-of-1d-array/
// Pattern: Prefix sum
// Idea: each answer = previous answer + current number, so reuse r[i-1] instead of re-adding from the start
// Time: O(n)   Space: O(n) for the result array (O(1) extra if we overwrite nums in place)
// Solved on my own? With worked example   Date: 2026-11-29
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        int[] r = new int[n];
        r[0] = nums[0];
        for (int i = 1; i < n; i++) {
            r[i] = r[i - 1] + nums[i];
        }
        return r;
    }
}
