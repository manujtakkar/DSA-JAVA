// Problem: https://leetcode.com/problems/contains-duplicate/
// Pattern: Hashing - "have I seen it?"
// Idea: walk the array; if the number is already stored, it's a duplicate; otherwise store it
// Time: O(n)   Space: O(n)
// Alternative: sort + compare neighbours -> O(n log n) time, O(1) extra space
// Solved on my own? With hint (pattern from lesson)   Date: 2026-12-09
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

import java.util.*;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();   // a HashSet<Integer> is enough here (value unused)
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                return true;
            }
            map.put(nums[i], 1);
        }
        return false;
    }
}
