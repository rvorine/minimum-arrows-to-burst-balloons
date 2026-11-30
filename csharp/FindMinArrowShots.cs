using System;

class FindMinArrowShots
{
    static int Solve(int[][] points)
    {
        if (points.Length == 0) return 0;

        // sort by right end (CompareTo avoids overflow from subtraction)
        Array.Sort(points, (a, b) => a[1].CompareTo(b[1]));

        int arrows = 1;
        int arrowX = points[0][1]; // shoot at the first balloon's right edge

        foreach (int[] p in points)
        {
            if (p[0] > arrowX)     // balloon not hit by the current arrow
            {
                arrows++;
                arrowX = p[1];
            }
        }
        return arrows;
    }

    static void Main()
    {
        Console.WriteLine(Solve(new int[][] { new[] { 10, 16 }, new[] { 2, 8 }, new[] { 1, 6 }, new[] { 7, 12 } })); // 2
        Console.WriteLine(Solve(new int[][] { new[] { 1, 2 }, new[] { 3, 4 }, new[] { 5, 6 }, new[] { 7, 8 } }));    // 4
        Console.WriteLine(Solve(new int[][] { new[] { 1, 2 }, new[] { 2, 3 }, new[] { 3, 4 }, new[] { 4, 5 } }));    // 2
    }
}
