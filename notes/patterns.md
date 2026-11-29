# Pattern cheat sheet

One entry per pattern: when to use it, a 3-line template, and 2 example problems. Add to this every Monday after the office lesson.

## Prefix sum
- **Use when:** you need range sums or running totals.
- **Template:** `prefix[i] = prefix[i-1] + nums[i]`. The sum of `l..r` is `prefix[r] - prefix[l-1]`.
- **Examples:** Running Sum of 1d Array, Subarray Sum Equals K
