[![Instagram](https://img.shields.io/badge/Instagram-lacopydepastel-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://instagram.com/lacopydepastel)
[![YouTube](https://img.shields.io/badge/YouTube-%40rvorine-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://youtube.com/@rvorine)

# Minimum Number of Arrows to Burst Balloons (LeetCode 452)

## Problem

Balloons are taped to a wall, each covering a horizontal range `[xstart, xend]`. An arrow shot straight up at position `x` bursts every balloon with `xstart <= x <= xend`. Return the **minimum number of arrows** needed to burst all balloons.

Example:

```
Input:  [[10,16],[2,8],[1,6],[7,12]]     Output: 2
        // arrow at x=6 hits [2,8] and [1,6]; arrow at x=11 hits [10,16] and [7,12]
Input:  [[1,2],[3,4],[5,6],[7,8]]        Output: 4
Input:  [[1,2],[2,3],[3,4],[4,5]]        Output: 2
```

## Solution

**Greedy: sort by end, shoot at the right edge.**

1. Sort balloons by their **right end**.
2. Shoot the first arrow at the right end of the first balloon. That is the farthest right it can go while still hitting that balloon, so it covers the most overlapping balloons.
3. Walk the rest. If a balloon starts **after** the arrow position (`start > arrowX`), the arrow misses it: fire a new arrow at its right end. Otherwise the current arrow already bursts it.

Touching edges count as overlap, so the check is a strict `start > arrowX` (`[1,2]` and `[2,3]` share x = 2).

Sorting by **start** would also be possible but needs extra bookkeeping to shrink the overlap; sorting by end keeps the check to one comparison.

Comparators use `compare` rather than subtraction, because coordinates reach ±2³¹ and `a - b` can overflow.

**Time:** O(n log n) — the sort dominates.
**Space:** O(1) extra (O(n) if the sort copies).

## Implementations

| Language | File |
|---|---|
| Python | [`python/find_min_arrow_shots.py`](python/find_min_arrow_shots.py) |
| Java | [`java/FindMinArrowShots.java`](java/FindMinArrowShots.java) |
| Kotlin | [`kotlin/FindMinArrowShots.kt`](kotlin/FindMinArrowShots.kt) |
| JavaScript | [`javascript/findMinArrowShots.js`](javascript/findMinArrowShots.js) |
| C# | [`csharp/FindMinArrowShots.cs`](csharp/FindMinArrowShots.cs) |
