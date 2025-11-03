package academy.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Утилита для рендеринга лабиринтов в строковом формате. */
public final class MazeRenderer {

    private MazeRenderer() {}

    /**
     * Рендерит лабиринт в строковом представлении.
     *
     * @param maze лабиринт для рендеринга
     * @return строка, представляющая лабиринт
     */
    public static String renderMaze(Maze maze) {
        CellType[][] cells = maze.cells();
        StringBuilder sb = new StringBuilder();
        for (CellType[] row : cells) {
            for (CellType cell : row) {
                sb.append(cell == CellType.WALL ? "#" : " ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Рендерит лабиринт с отображением пути в строковом формате.
     *
     * @param maze лабиринт для рендеринга
     * @param path путь, который нужно отобразить
     * @return строка, представляющая лабиринт с путём
     */
    public static String renderMazeWithPath(Maze maze, Path path) {
        final CellType[][] cells = maze.cells();
        final Point[] points = path.points();
        final Point startPoint = points[0];
        final Point endPoint = points[points.length - 1];

        Set<Point> pathSet = new HashSet<>(List.of(points));

        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < cells.length; y++) {
            for (int x = 0; x < cells[0].length; x++) {
                Point point = new Point(x, y);
                if (point.equals(startPoint)) {
                    sb.append("O");
                } else if (point.equals(endPoint)) {
                    sb.append("X");
                } else if (pathSet.contains(point)) {
                    sb.append(".");
                } else {
                    sb.append(cells[y][x] == CellType.WALL ? "#" : " ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
