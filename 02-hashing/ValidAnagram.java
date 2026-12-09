// Problem: https://leetcode.com/problems/valid-anagram/
// Pattern: Hashing - counting
// Idea: count letters of s, then "spend" them with t; any missing letter -> false;
//       remove a key when its count hits 0, so the map is empty only if counts match exactly
// Time: O(n)   Space: O(k) for k distinct chars (int[26] would make it O(1) for lowercase-only)
// Solved on my own? With hint (pattern from lesson)   Date: 2026-12-09
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (!map.containsKey(ch)) {
                return false;
            }
            map.put(ch, map.get(ch) - 1);
            if (map.get(ch) == 0) {
                map.remove(ch);
            }
        }
        return map.isEmpty();
    }
}
