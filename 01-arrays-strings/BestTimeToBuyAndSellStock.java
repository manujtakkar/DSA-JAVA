// Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// Pattern: Array, one pass (track running minimum)
// Idea: keep the lowest price seen so far (best day to have bought); at each day,
//       selling today gives prices[i] - minSoFar, so keep the max of that
// Time: O(n)   Space: O(1)
// Solved on my own? With hint   Date: 2026-11-30
// Revisions: Day +3 [ ]  Day +7 [ ]  Day +21 [ ]

class Solution {
    public int maxProfit(int[] prices) {
        int buy = Integer.MAX_VALUE, sell = 0;   // buy = min price so far, sell = best profit so far
        for (int i = 0; i < prices.length; i++) {
            buy = Math.min(buy, prices[i]);
            sell = Math.max(sell, prices[i] - buy);
        }
        return sell;
    }
}
