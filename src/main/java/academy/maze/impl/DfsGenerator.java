package academy.maze.impl;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Генератор лабиринта методом поиска в глубину (DFS). */
public class DfsGenerator implements Generator {

    private static final List<Point> DIRECTIONS =
            List.of(new Point(0, -2), new Point(0, 2), new Point(-2, 0), new Point(2, 0));
    private static final Random RANDOM = new Random();

    // Singleton
    public static final DfsGenerator INSTANCE = new DfsGenerator();

    private DfsGenerator() {}

    @Override
    public Maze generate(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }

        final int rows = 2 * height + 1;
        final int cols = 2 * width + 1;
        final CellType[][] cells = new CellType[rows][cols];

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                cells[y][x] = CellType.WALL;
            }
        }

        final int startX = 2 * RANDOM.nextInt(width) + 1;
        final int startY = 2 * RANDOM.nextInt(height) + 1;

        dfs(cells, startX, startY, cols, rows);

        return new Maze(cells);
    }

    private void dfs(CellType[][] cells, int x, int y, int cols, int rows) {
        cells[y][x] = CellType.PATH;

        List<Point> dirs = new ArrayList<>(DIRECTIONS);
        Collections.shuffle(dirs, RANDOM);
        //noinspection ForEachWithRecordPatternCanBeUsed
        for (Point dir : dirs) {
            int dirX = dir.x();
            int dirY = dir.y();
            int newX = x + dirX;
            int newY = y + dirY;
            if (newX > 0 && newX < cols - 1 && newY > 0 && newY < rows - 1 && cells[newY][newX] == CellType.WALL) {
                cells[y + dirY / 2][x + dirX / 2] = CellType.PATH;
                dfs(cells, newX, newY, cols, rows);
            }
        }
    }
}
