// Problem: https://leetcode.com/problems/group-anagrams/
// Pattern: Hashing - group by a signature key
// Idea: anagrams share the same letter counts; build a key like "a1e1t1" from an int[26]
//       count and group words in HashMap<key, List<word>>
// Time: O(n * k) for n words of length k (no sorting)   Space: O(n * k)
// Solved on my own? With hint (approach from lesson)   Date: 2026-12-12
// Redo: 2026-12-14 - re-coded after the video, understood line by line
// Video: https://www.youtube.com/watch?v=vzdNOK2oB2E
// Revisions: Day +3 [x] (redo 14 Dec)  Day +7 [ ]  Day +21 [ ]

import java.util.*;

class Solution {
    public String getSignature(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                sb.append((char) ('a' + i)).append(count[i]);
            }
        }
        return sb.toString();
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> groups = new HashMap<>();
        for (String s : strs) {
            groups.computeIfAbsent(getSignature(s), k -> new ArrayList<>()).add(s);
        }
        result.addAll(groups.values());
        return result;
    }
}
