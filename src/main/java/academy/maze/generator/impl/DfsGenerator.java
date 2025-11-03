package academy.maze.generator.impl;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.generator.AbstractGenerator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Генератор лабиринта методом поиска в глубину (DFS). */
public final class DfsGenerator extends AbstractGenerator {

    // Singleton
    public static final DfsGenerator INSTANCE = new DfsGenerator();

    private DfsGenerator() {}

    @Override
    protected Maze generateInternal(CellType[][] cells, int startX, int startY, int cols, int rows) {
        dfs(cells, startX, startY, cols, rows);
        return new Maze(cells);
    }

    private void dfs(CellType[][] cells, int x, int y, int cols, int rows) {
        cells[y][x] = CellType.PATH;

        final List<int[]> dirs = new ArrayList<>(DIRECTIONS);
        Collections.shuffle(dirs, RANDOM);

        for (int[] dir : dirs) {
            final int newX = x + dir[0];
            final int newY = y + dir[1];
            if (newX > 0 && newX < cols - 1 && newY > 0 && newY < rows - 1 && cells[newY][newX] == CellType.WALL) {
                cells[y + dir[1] / 2][x + dir[0] / 2] = CellType.PATH;
                dfs(cells, newX, newY, cols, rows);
            }
        }
    }
}
