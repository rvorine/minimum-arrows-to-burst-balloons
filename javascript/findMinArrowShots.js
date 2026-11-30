function findMinArrowShots(points) {
  if (points.length === 0) return 0;

  const sorted = [...points].sort((a, b) => a[1] - b[1]); // sort by right end

  let arrows = 1;
  let arrowX = sorted[0][1]; // shoot at the first balloon's right edge

  for (const [start, end] of sorted) {
    if (start > arrowX) {    // balloon not hit by the current arrow
      arrows++;
      arrowX = end;
    }
  }
  return arrows;
}

console.log(findMinArrowShots([[10, 16], [2, 8], [1, 6], [7, 12]])); // 2
console.log(findMinArrowShots([[1, 2], [3, 4], [5, 6], [7, 8]]));    // 4
console.log(findMinArrowShots([[1, 2], [2, 3], [3, 4], [4, 5]]));    // 2

module.exports = { findMinArrowShots };
