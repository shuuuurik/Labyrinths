package academy.maze.generator.impl;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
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
    protected Maze generateInternal(GridContext ctx, Point start) {
        dfs(ctx, start);
        return new Maze(ctx.cells());
    }

    private void dfs(GridContext ctx, Point point) {
        final int x = point.x();
        final int y = point.y();
        final int cols = ctx.cols();
        final int rows = ctx.rows();
        ctx.cells()[y][x] = CellType.PATH;

        final List<int[]> dirs = new ArrayList<>(DIRECTIONS);
        Collections.shuffle(dirs, RANDOM);

        for (int[] dir : dirs) {
            final int newX = x + dir[0];
            final int newY = y + dir[1];
            final Point newPoint = new Point(newX, newY);
            if (newX > 0 && newX < cols - 1 && newY > 0 && newY < rows - 1 && ctx.cellAt(newPoint) == CellType.WALL) {
                ctx.cells()[y + dir[1] / 2][x + dir[0] / 2] = CellType.PATH;
                dfs(ctx, newPoint);
            }
        }
    }
}
