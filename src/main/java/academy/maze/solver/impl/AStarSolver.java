package academy.maze.solver.impl;

import academy.maze.dto.Point;
import academy.maze.solver.AbstractHeuristicSolver;

/** Решатель лабиринта, реализующий алгоритм A-star (манхэттенская эвристика). */
public final class AStarSolver extends AbstractHeuristicSolver {

    // Singleton
    public static final AStarSolver INSTANCE = new AStarSolver();

    private AStarSolver() {}

    @Override
    protected int heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y()); // Manhattan
    }

    private record Node(Point point, int f) {}
}
