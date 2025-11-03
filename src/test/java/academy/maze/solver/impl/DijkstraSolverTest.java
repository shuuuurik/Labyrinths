package academy.maze.solver.impl;

import academy.maze.solver.AbstractSolverTest;
import academy.maze.solver.Solver;

public class DijkstraSolverTest extends AbstractSolverTest {

    @Override
    protected Solver solver() {
        return DijkstraSolver.INSTANCE;
    }
}
