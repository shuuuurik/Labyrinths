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
    protected Maze generateInternal(CellType[][] cells, int startX, int startY, int cols, int rows) {
        final RandomizedSet<Point> candidates = new RandomizedSet<>(RANDOM);
        addNeighbors(startX, startY, candidates, cols, rows, cells);

        while (!candidates.isEmpty()) {
            final Point candidate = candidates.getRandom();
            candidates.remove(candidate);

            final Point neighborInMaze = getRandomInMazeNeighbor(candidate.x(), candidate.y(), cols, rows, cells);
            if (neighborInMaze == null) continue;

            final int wallX = (int) ((long) candidate.x() + neighborInMaze.x()) / 2;
            final int wallY = (int) ((long) candidate.y() + neighborInMaze.y()) / 2;
            cells[wallY][wallX] = CellType.PATH;
            cells[candidate.y()][candidate.x()] = CellType.PATH;

            addNeighbors(candidate.x(), candidate.y(), candidates, cols, rows, cells);
        }

        return new Maze(cells);
    }

    private void addNeighbors(int x, int y, RandomizedSet<Point> candidates, int cols, int rows, CellType[][] cells) {
        for (int[] dir : DIRECTIONS) {
            final int newX = x + dir[0];
            final int newY = y + dir[1];
            if (newX >= 0 && newX < cols - 1 && newY >= 0 && newY < rows - 1 && cells[newY][newX] == CellType.WALL) {
                final Point point = new Point(newX, newY);
                if (!candidates.contains(point)) {
                    candidates.add(point);
                }
            }
        }
    }

    private Point getRandomInMazeNeighbor(int x, int y, int cols, int rows, CellType[][] cells) {
        final List<Point> neighbors = new ArrayList<>();
        for (int[] dir : DIRECTIONS) {
            final int newX = x + dir[0];
            final int newY = y + dir[1];
            if (newX >= 0 && newX < cols && newY >= 0 && newY < rows && cells[newY][newX] == CellType.PATH) {
                neighbors.add(new Point(newX, newY));
            }
        }
        return neighbors.isEmpty() ? null : neighbors.get(RANDOM.nextInt(neighbors.size()));
    }
}
