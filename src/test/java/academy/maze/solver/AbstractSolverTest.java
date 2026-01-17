package academy.maze.solver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.utils.PathTestUtils;
import org.junit.jupiter.api.Test;

public abstract class AbstractSolverTest {

    protected abstract Solver solver();

    protected final CellType P = CellType.PATH;
    protected final CellType W = CellType.WALL;
    protected final CellType C = CellType.COIN;
    protected final CellType SA = CellType.SAND;
    protected final CellType SW = CellType.SWAMP;

    @Test
    void solve_invalidStart_throwsException() {
        final CellType[][] cells = {
            {W, W, W},
            {W, P, W},
            {W, W, W}
        };
        final Maze maze = new Maze(cells);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> solver().solve(maze, new Point(0, 0), new Point(1, 1)));
        assertEquals("Start or end point is not valid", ex.getMessage());
    }

    @Test
    void solve_simpleMaze_returnsDirectPath() {
        CellType[][] cells = {
            {W, W, W, W, W},
            {W, P, P, P, W},
            {W, W, W, P, W},
            {W, W, W, P, W},
            {W, W, W, W, W}
        };
        final Maze maze = new Maze(cells);
        final Point start = new Point(1, 1);
        final Point end = new Point(3, 3);

        final Path path = solver().solve(maze, start, end);

        PathTestUtils.assertValidPath(maze, path, start, end);
        assertEquals(5, path.points().length);
        assertEquals(start, path.points()[0]);
        assertEquals(end, path.points()[path.points().length - 1]);
    }

    @Test
    void solve_startEqualsEnd_returnsSinglePointPath() {
        final CellType[][] cells = {
            {W, W, W},
            {W, P, W},
            {W, W, W}
        };
        final Maze maze = new Maze(cells);
        final Point point = new Point(1, 1);

        final Path path = solver().solve(maze, point, point);

        PathTestUtils.assertValidPath(maze, path, point, point);
        assertEquals(1, path.points().length);
        assertEquals(point, path.points()[0]);
    }

    @Test
    void solve_unreachableEnd_returnsEmptyPath() {
        final CellType[][] cells = {
            {W, W, W, W, W},
            {W, P, W, P, W},
            {W, P, W, P, W},
            {W, W, W, W, W}
        };
        final Maze maze = new Maze(cells);

        final Path path = solver().solve(maze, new Point(1, 1), new Point(3, 1));

        assertTrue(path.isEmpty(), "Path should be empty when destination unreachable");
    }

    @Test
    void solve_multiplePaths_returnsShortestPath() {
        final CellType[][] cells = {
            {W, W, W, W, W},
            {W, P, P, P, W},
            {W, P, W, P, W},
            {W, P, P, P, W},
            {W, W, W, W, W}
        };
        final Maze maze = new Maze(cells);
        final Point start = new Point(1, 1);
        final Point end = new Point(3, 2);

        final Path path = solver().solve(maze, start, end);

        PathTestUtils.assertValidPath(maze, path, start, end);
        assertEquals(4, path.points().length);
        assertEquals(start, path.points()[0]);
        assertEquals(end, path.points()[path.points().length - 1]);
    }
}
