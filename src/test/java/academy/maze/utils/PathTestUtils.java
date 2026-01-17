package academy.maze.utils;

import static academy.utils.MazeUtils.isValidPathCell;
import static org.assertj.core.api.Fail.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;

public final class PathTestUtils {

    private PathTestUtils() {}

    /**
     * Проверяет, что путь корректен: начинается и заканчивается в нужных точках, все клетки проходимы и соседние точки
     * связаны.
     */
    public static void assertValidPath(Maze maze, Path path, Point start, Point end) {
        if (path.isEmpty()) {
            fail("Path is empty but expected a valid path");
        }

        Point[] points = path.points();
        assertEquals(start, points[0], "Path must start at the given start point");
        assertEquals(end, points[points.length - 1], "Path must end at the given end point");

        final CellType[][] cells = maze.cells();
        final int rows = cells.length;
        final int cols = cells[0].length;

        for (int i = 0; i < points.length; i++) {
            Point p = points[i];
            assertTrue(isValidPathCell(cells, p, rows, cols), "Path contains a wall at " + p);
            if (i > 0) {
                Point prev = points[i - 1];
                final int dx = Math.abs(p.x() - prev.x());
                final int dy = Math.abs(p.y() - prev.y());
                assertEquals(1, dx + dy, "Points are not adjacent: " + prev + " -> " + p);
            }
        }
    }
}
