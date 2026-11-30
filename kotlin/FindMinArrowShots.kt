fun findMinArrowShots(points: Array<IntArray>): Int {
    if (points.isEmpty()) return 0

    val sorted = points.sortedBy { it[1] } // sort by right end

    var arrows = 1
    var arrowX = sorted[0][1] // shoot at the first balloon's right edge

    for ((start, end) in sorted) {
        if (start > arrowX) { // balloon not hit by the current arrow
            arrows++
            arrowX = end
        }
    }
    return arrows
}

fun main() {
    println(findMinArrowShots(arrayOf(intArrayOf(10, 16), intArrayOf(2, 8), intArrayOf(1, 6), intArrayOf(7, 12)))) // 2
    println(findMinArrowShots(arrayOf(intArrayOf(1, 2), intArrayOf(3, 4), intArrayOf(5, 6), intArrayOf(7, 8))))    // 4
    println(findMinArrowShots(arrayOf(intArrayOf(1, 2), intArrayOf(2, 3), intArrayOf(3, 4), intArrayOf(4, 5))))    // 2
}
