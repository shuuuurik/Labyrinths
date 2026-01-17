package academy.maze.solver.impl;

import academy.maze.dto.Point;
import academy.maze.solver.AbstractHeuristicSolver;

/** Решатель лабиринта, реализующий алгоритм Дейкстры. */
public final class DijkstraSolver extends AbstractHeuristicSolver {

    // Singleton
    public static final DijkstraSolver INSTANCE = new DijkstraSolver();

    private DijkstraSolver() {}

    @Override
    protected int heuristic(Point a, Point b) {
        return 0;
    }
}
