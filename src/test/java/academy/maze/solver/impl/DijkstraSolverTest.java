package academy.maze.solver.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.solver.AbstractSolverTest;
import academy.maze.solver.Solver;
import academy.maze.utils.PathTestUtils;
import org.junit.jupiter.api.Test;

public class DijkstraSolverTest extends AbstractSolverTest {

    @Override
    protected Solver solver() {
        return DijkstraSolver.INSTANCE;
    }

    @Test
    void solve_prefersCheaperSurface() {
        final CellType[][] cells = {
            {W, W, W, W, W},
            {W, P, SA, C, W},
            {W, C, SW, C, W},
            {W, C, C, C, W},
            {W, W, W, W, W}
        };
        final Maze maze = new Maze(cells);
        final Point start = new Point(1, 1);
        final Point end = new Point(3, 1);

        final Path path = solver().solve(maze, start, end);

        PathTestUtils.assertValidPath(maze, path, start, end);
        //        assertEquals(7, path.points().length, "Solver should avoid costly SAND and SWAMP cells");
        assertEquals(0, path.totalCost(), "Solver should avoid costly SAND and SWAMP cells");
        assertEquals(start, path.points()[0]);
        assertEquals(end, path.points()[path.points().length - 1]);
    }
}
