package academy.maze.generator.impl;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import academy.maze.generator.AbstractGenerator;
import academy.utils.RandomizedSet;
import java.util.ArrayList;
import java.util.List;

/** Генератор лабиринта упрощённым алгоритмом Прима. */
public final class PrimGenerator extends AbstractGenerator {

    // Singleton
    public static final PrimGenerator INSTANCE = new PrimGenerator();

    private PrimGenerator() {}

    @Override
    protected Maze generateInternal(GridContext ctx, Point start) {
        final RandomizedSet<Point> candidates = new RandomizedSet<>(RANDOM);
        final CellType[][] cells = ctx.cells();
        addNeighbors(ctx, start, candidates);

        while (!candidates.isEmpty()) {
            final Point candidate = candidates.getRandom();
            candidates.remove(candidate);

            Point candidatePos = new Point(candidate.x(), candidate.y());
            final Point neighborInMaze = getRandomInMazeNeighbor(ctx, candidatePos);
            if (neighborInMaze == null) continue;

            final int wallX = (int) ((long) candidate.x() + neighborInMaze.x()) / 2;
            final int wallY = (int) ((long) candidate.y() + neighborInMaze.y()) / 2;
            cells[wallY][wallX] = CellType.PATH;
            cells[candidate.y()][candidate.x()] = CellType.PATH;

            addNeighbors(ctx, candidatePos, candidates);
        }

        return new Maze(cells);
    }

    private void addNeighbors(GridContext ctx, Point point, RandomizedSet<Point> candidates) {
        for (int[] dir : DIRECTIONS) {
            final Point newPoint = new Point(point.x() + dir[0], point.y() + dir[1]);
            if (ctx.inBounds(newPoint) && ctx.cellAt(newPoint) == CellType.WALL && !candidates.contains(newPoint)) {
                candidates.add(newPoint);
            }
        }
    }

    private Point getRandomInMazeNeighbor(GridContext ctx, Point point) {
        final List<Point> neighbors = new ArrayList<>();
        for (int[] dir : DIRECTIONS) {
            final Point newPoint = new Point(point.x() + dir[0], point.y() + dir[1]);
            if (ctx.inBounds(newPoint) && ctx.cellAt(newPoint) == CellType.PATH) {
                neighbors.add(newPoint);
            }
        }
        return neighbors.isEmpty() ? null : neighbors.get(RANDOM.nextInt(neighbors.size()));
    }
}
