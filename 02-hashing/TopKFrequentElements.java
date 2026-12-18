// Problem: https://leetcode.com/problems/top-k-frequent-elements/
// Pattern: Hashing (count) + bucket sort by frequency
// Idea: count with a HashMap; bucket[f] holds numbers seen f times (f <= n);
//       walk buckets from high to low until k numbers are collected
// Time: O(n)   Space: O(n)
// Solved on my own? With hint (approach from lesson)   Date: 2026-12-12
// Redo: 2026-12-15 - re-coded after the video, understood buckets line by line
// Video: https://www.youtube.com/watch?v=YPTqKIgVk-k
// Revisions: Day +3 [x] (redo 15 Dec)  Day +7 [ ]  Day +21 [ ]

import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();            // step 1: count
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<Integer>[] bucket = new ArrayList[n + 1];              // step 2: bucket[freq]
        for (int key : map.keySet()) {
            int freq = map.get(key);
            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }
        int[] ans = new int[k];                                     // step 3: highest freq first
        int index = 0;
        for (int i = bucket.length - 1; i >= 0 && index < k; i--) {
            if (bucket[i] != null) {
                for (int num : bucket[i]) {
                    ans[index++] = num;
                    if (index == k) break;
                }
            }
        }
        return ans;
    }
}
