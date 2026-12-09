// Problem: https://leetcode.com/problems/two-sum/
// Pattern: Hashing - HashMap<value, index> ("where is the number I need?")
// Idea: for each nums[i], the partner it needs is target - nums[i]; if that partner is
//       already in the map, return both indices; otherwise store nums[i] -> i and move on
// Time: O(n)   Space: O(n)
// Solved on my own? With hint (pattern from lesson)   Date: 2026-12-09
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int secondNum = target - nums[i];
            if (map.containsKey(secondNum)) {          // check BEFORE putting nums[i]
                return new int[] { map.get(secondNum), i };
            }
            map.put(nums[i], i);
        }
        return new int[] {};   // problem guarantees exactly one answer, so never reached
    }
}
