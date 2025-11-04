package academy.maze.renderer.impl;

import academy.maze.dto.CellType;
import academy.maze.renderer.AbstractMazeRenderer;

public class SimpleMazeRenderer extends AbstractMazeRenderer {

    // Singleton
    public static final SimpleMazeRenderer INSTANCE = new SimpleMazeRenderer();

    private SimpleMazeRenderer() {}

    @Override
    protected char symbolForCell(CellType[][] cells, int x, int y) {
        return cells[y][x].symbol();
    }
}
