package academy.maze.solver;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.List;

/**
 * Базовый класс для решателей лабиринта. Конкретные алгоритмы (например, Дейкстра или A*) реализуют метод
 * {@link #solveInternal(CellType[][], Point, Point, int, int)}.
 */
public abstract class AbstractSolver implements Solver {
    protected static final List<int[]> DIRECTIONS =
            List.of(new int[] {0, -1}, new int[] {0, 1}, new int[] {-1, 0}, new int[] {1, 0});

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        final CellType[][] cells = maze.cells();
        final int rows = cells.length;
        final int cols = cells[0].length;

        if (!isValidPathCell(cells, start, rows, cols) || !isValidPathCell(cells, end, rows, cols)) {
            throw new IllegalArgumentException("Start or end point is not valid");
        }

        // Конкретная реализация
        return solveInternal(cells, start, end, cols, rows);
    }

    /** Проверяет, является ли указанная точка корректной и проходимой */
    protected boolean isValidPathCell(CellType[][] cells, Point p, int rows, int cols) {
        return p.x() >= 0 && p.x() < cols && p.y() >= 0 && p.y() < rows && cells[p.y()][p.x()] == CellType.PATH;
    }

    /**
     * Реализуется конкретным решателем.
     *
     * @param cells матрица клеток лабиринта
     * @param start стартовая точка
     * @param end конечная точка
     * @param cols количество столбцов
     * @param rows количество строк
     * @return найденный путь или {@link Path#empty()}, если путь отсутствует
     */
    protected abstract Path solveInternal(CellType[][] cells, Point start, Point end, int cols, int rows);
}
