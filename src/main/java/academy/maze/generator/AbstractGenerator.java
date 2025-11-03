package academy.maze.generator;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.List;
import java.util.Random;

/**
 * Базовый класс для генераторов лабиринтов. Конкретные алгоритмы (например, Dfs, Прим) реализуют метод
 * {@link #generateInternal(CellType[][], int, int, int, int)}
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
        return generateInternal(cells, startX, startY, cols, rows);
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
     * @param cells матрица ячеек (изначально со стенами)
     * @param startX x-координата стартовой ячейки
     * @param startY y-координата стартовой ячейки
     * @param cols общее количество столбцов
     * @param rows общее количество строк
     */
    protected abstract Maze generateInternal(CellType[][] cells, int startX, int startY, int cols, int rows);
}
