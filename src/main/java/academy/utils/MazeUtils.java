package academy.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Point;

public final class MazeUtils {

    private MazeUtils() {}

    /** Проверяет, является ли указанная точка корректной и проходимой */
    public static boolean isValidPathCell(CellType[][] cells, Point p, int rows, int cols) {
        return p.x() >= 0 && p.x() < cols && p.y() >= 0 && p.y() < rows && cells[p.y()][p.x()] == CellType.PATH;
    }
}
