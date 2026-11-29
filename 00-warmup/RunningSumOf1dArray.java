// Problem: https://leetcode.com/problems/running-sum-of-1d-array/
// Idea: each answer = previous answer + current number (prefix sum)
// Time: O(n)   Space: O(n) for the result array
// Solved on my own? Saw solution (worked example)   Date: 2026-11-29

class Solution {
    public int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] + nums[i]; // previous answer + current number
        }
        return result;
    }
}
