// Problem: https://leetcode.com/problems/move-zeroes/
// Pattern: Two pointers (read pointer + write pointer)
// Idea: left marks where the next non-zero goes; right scans; swapping each non-zero to
//       left keeps the non-zero order and pushes zeros to the end
// Time: O(n)   Space: O(1)
// Solved on my own? With hint (approach from lesson)   Date: 2026-12-12
// Redo: 2026-12-14 - re-coded after the video; understood why left++ (next free slot)
// Video: https://www.youtube.com/watch?v=aayNRwUN3Do
// Revisions: Day +3 [x] (redo 14 Dec)  Day +7 [ ]  Day +21 [ ]

class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
    }
}
