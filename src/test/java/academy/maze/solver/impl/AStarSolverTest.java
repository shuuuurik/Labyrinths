package academy.maze.solver.impl;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.generator.impl.DfsGenerator;
import academy.maze.solver.AbstractSolverTest;
import academy.maze.solver.Solver;
import academy.maze.utils.PathTestUtils;
import org.junit.jupiter.api.Test;

public class AStarSolverTest extends AbstractSolverTest {

    @Override
    protected Solver solver() {
        return AStarSolver.INSTANCE;
    }

    @Test
    void astar_findsSamePathAsDijkstra() {
        final Maze maze = DfsGenerator.INSTANCE.generate(5, 5);
        final Point start = new Point(1, 1);
        final Point end = new Point(9, 9);

        final Path dijkstraPath = DijkstraSolver.INSTANCE.solve(maze, start, end);
        final Path astarPath = solver().solve(maze, start, end);

        PathTestUtils.assertValidPath(maze, dijkstraPath, start, end);
        PathTestUtils.assertValidPath(maze, astarPath, start, end);
        assertEquals(dijkstraPath.points().length, astarPath.points().length);
        assertArrayEquals(dijkstraPath.points(), astarPath.points());
    }
}
