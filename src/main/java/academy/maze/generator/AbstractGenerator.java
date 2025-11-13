package academy.maze.generator;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.List;
import java.util.Random;

/**
 * Базовый класс для генераторов лабиринтов. Конкретные алгоритмы (например, Dfs, Прим) реализуют метод
 * {@link #generateInternal(GridContext, Point)}
 */
public abstract class AbstractGenerator implements Generator {

    protected static final Random RANDOM = new Random();

    protected static final List<int[]> DIRECTIONS =
            List.of(new int[] {0, -2}, new int[] {0, 2}, new int[] {-2, 0}, new int[] {2, 0});

    @Override
    public final Maze generate(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }

        final int rows = 2 * height + 1;
        final int cols = 2 * width + 1;
        final CellType[][] cells = createWallGrid(rows, cols);

        final int startX = randomCellCoord(width);
        final int startY = randomCellCoord(height);

        cells[startY][startX] = CellType.PATH;

        // Конкретная реализация
        return generateInternal(new GridContext(cells), new Point(startX, startY));
    }

    /** Создает матрицу ячеек лабиринта, изначально состоящего из стен. */
    private CellType[][] createWallGrid(int rows, int cols) {
        final CellType[][] cells = new CellType[rows][cols];
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                cells[y][x] = CellType.WALL;
            }
        }
        return cells;
    }

    /** Случайная координата ячейки в "логических" координатах (1, 3, 5, …). */
    private int randomCellCoord(int size) {
        return 2 * RANDOM.nextInt(size) + 1;
    }

    /**
     * Реализуется конкретным генератором.
     *
     * @param gridContext матрица ячеек
     * @param start стартовая точка
     * @return лабиринт
     */
    protected abstract Maze generateInternal(GridContext gridContext, Point start);

    public record GridContext(CellType[][] cells) {
        public int rows() {
            return cells.length;
        }

        public int cols() {
            return cells[0].length;
        }

        public CellType cellAt(Point p) {
            return cells[p.y()][p.x()];
        }

        public boolean inBounds(Point p) {
            return p.x() >= 0 && p.x() < cols() && p.y() >= 0 && p.y() < rows();
        }
    }
}
