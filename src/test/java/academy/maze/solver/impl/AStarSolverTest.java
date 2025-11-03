package academy.maze.solver.impl;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.generator.impl.DfsGenerator;
import academy.maze.solver.Solver;
import org.junit.jupiter.api.Test;

public class AStarSolverTest {

    private final Solver solver = AStarSolver.INSTANCE;

    @Test
    void astar_findsSamePathAsDijkstra() {
        final Maze maze = DfsGenerator.INSTANCE.generate(5, 5);
        final Point start = new Point(1, 1);
        final Point end = new Point(9, 9);

        final Path dijkstraPath = DijkstraSolver.INSTANCE.solve(maze, start, end);
        final Path astarPath = solver.solve(maze, start, end);

        assertEquals(dijkstraPath.points().length, astarPath.points().length);
        assertArrayEquals(dijkstraPath.points(), astarPath.points());
    }

    @Test
    void solve_invalidStart_throwsException() {
        final CellType W = CellType.WALL;
        final CellType P = CellType.PATH;
        final CellType[][] cells = {
            {W, W, W},
            {W, P, W},
            {W, W, W}
        };
        final Maze maze = new Maze(cells);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> solver.solve(maze, new Point(0, 0), new Point(1, 1)));
        assertEquals("Start or end point is not valid", ex.getMessage());
    }

    @Test
    void solve_simpleMaze_returnsDirectPath() {
        final CellType P = CellType.PATH;
        final CellType W = CellType.WALL;
        CellType[][] cells = {
            {W, W, W, W, W},
            {W, P, P, P, W},
            {W, W, W, P, W},
            {W, W, W, P, W},
            {W, W, W, W, W}
        };
        final Maze maze = new Maze(cells);

        final Path path = solver.solve(maze, new Point(1, 1), new Point(3, 3));

        assertEquals(5, path.points().length);
        assertEquals(new Point(1, 1), path.points()[0]);
        assertEquals(new Point(3, 3), path.points()[path.points().length - 1]);
    }

    @Test
    void solve_startEqualsEnd_returnsSinglePointPath() {
        final CellType W = CellType.WALL;
        final CellType P = CellType.PATH;
        final CellType[][] cells = {
            {W, W, W},
            {W, P, W},
            {W, W, W}
        };
        final Maze maze = new Maze(cells);
        final Point point = new Point(1, 1);

        final Path path = solver.solve(maze, point, point);

        assertEquals(1, path.points().length);
        assertEquals(point, path.points()[0]);
    }

    @Test
    void solve_unreachableEnd_returnsEmptyPath() {
        final CellType W = CellType.WALL;
        final CellType P = CellType.PATH;
        final CellType[][] cells = {
            {W, W, W, W, W},
            {W, P, W, P, W},
            {W, P, W, P, W},
            {W, W, W, W, W}
        };
        final Maze maze = new Maze(cells);

        final Path path = solver.solve(maze, new Point(1, 1), new Point(3, 1));

        assertTrue(path.isEmpty(), "Path should be empty when destination unreachable");
    }
}
