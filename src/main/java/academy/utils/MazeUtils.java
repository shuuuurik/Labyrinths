package academy.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Point;

public final class MazeUtils {

    private MazeUtils() {}

    /** Проверяет, является ли указанная точка корректной и проходимой */
    public static boolean isValidPathCell(CellType[][] cells, Point p, int rows, int cols) {
        return p.x() >= 0 && p.x() < cols && p.y() >= 0 && p.y() < rows && cells[p.y()][p.x()].isPassable();
    }

    /** Выбирает символ для unicode-символа стены в зависимости от ее соседей */
    public static char selectUnicodeWallSymbol(CellType[][] cells, int x, int y) {
        boolean up = y > 0 && cells[y - 1][x] == CellType.WALL;
        boolean down = y < cells.length - 1 && cells[y + 1][x] == CellType.WALL;
        boolean left = x > 0 && cells[y][x - 1] == CellType.WALL;
        boolean right = x < cells[0].length - 1 && cells[y][x + 1] == CellType.WALL;

        int mask = (up ? 8 : 0) | (down ? 4 : 0) | (left ? 2 : 0) | (right ? 1 : 0);

        return switch (mask) {
            case 0b0000 -> '#';
            case 0b0001 -> '╶';
            case 0b0010 -> '╴';
            case 0b0100 -> '╷';
            case 0b1000 -> '╵';
            case 0b0011 -> '─';
            case 0b1100 -> '│';
            case 0b0101 -> '┌';
            case 0b0110 -> '┐';
            case 0b1001 -> '└';
            case 0b1010 -> '┘';
            case 0b0111 -> '┬';
            case 0b1011 -> '┴';
            case 0b1101 -> '├';
            case 0b1110 -> '┤';
            case 0b1111 -> '┼';
            default -> '#'; // для изолированных стен
        };
    }
}
