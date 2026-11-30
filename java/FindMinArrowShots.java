import java.util.Arrays;

public class FindMinArrowShots {

    static int findMinArrowShots(int[][] points) {
        if (points.length == 0) return 0;

        // sort by right end (Integer.compare avoids overflow from subtraction)
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

        int arrows = 1;
        int arrowX = points[0][1]; // shoot at the first balloon's right edge

        for (int[] p : points) {
            if (p[0] > arrowX) {   // balloon not hit by the current arrow
                arrows++;
                arrowX = p[1];
            }
        }
        return arrows;
    }

    public static void main(String[] args) {
        System.out.println(findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}})); // 2
        System.out.println(findMinArrowShots(new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}}));    // 4
        System.out.println(findMinArrowShots(new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}}));    // 2
    }
}
