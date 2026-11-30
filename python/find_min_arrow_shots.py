def find_min_arrow_shots(points):
    if not points:
        return 0

    points = sorted(points, key=lambda p: p[1])  # sort by right end

    arrows = 1
    arrow_x = points[0][1]  # shoot at the first balloon's right edge

    for start, end in points[1:]:
        if start > arrow_x:  # balloon not hit by the current arrow
            arrows += 1
            arrow_x = end

    return arrows


if __name__ == "__main__":
    print(find_min_arrow_shots([[10, 16], [2, 8], [1, 6], [7, 12]]))  # 2
    print(find_min_arrow_shots([[1, 2], [3, 4], [5, 6], [7, 8]]))     # 4
    print(find_min_arrow_shots([[1, 2], [2, 3], [3, 4], [4, 5]]))     # 2
