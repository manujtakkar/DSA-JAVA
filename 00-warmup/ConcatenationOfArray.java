// Problem: https://leetcode.com/problems/concatenation-of-array/
// Pattern: Array basics (index mapping)
// Idea: every nums[i] appears twice in the answer: at index i (first half) and at index i + n (second half)
// Time: O(n)   Space: O(n) for the 2n-sized result (unavoidable, it is the output)
// Solved on my own? With hints   Date: 2026-11-30
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] arr = new int[2 * n];
        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];       // first half
            arr[i + n] = nums[i];   // second half
        }
        return arr;
    }
}
