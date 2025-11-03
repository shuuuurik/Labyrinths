package academy.maze.solver;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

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

    /** Восстанавливает путь из матрицы предыдущих вершин */
    protected Path reconstructPath(Point[][] prev, Point end) {
        final List<Point> path = new ArrayList<>();
        Point current = end;
        while (current != null) {
            path.add(current);
            current = prev[current.y()][current.x()];
        }
        Collections.reverse(path);
        return new Path(path.toArray(new Point[0]));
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
    protected @NotNull abstract Path solveInternal(CellType[][] cells, Point start, Point end, int cols, int rows);
}
