package academy.maze.renderer.impl;

import academy.maze.dto.CellType;
import academy.maze.renderer.AbstractMazeRenderer;
import academy.utils.MazeUtils;

public class PrettyMazeRenderer extends AbstractMazeRenderer {

    // Singleton
    public static final PrettyMazeRenderer INSTANCE = new PrettyMazeRenderer();

    private PrettyMazeRenderer() {}

    @Override
    protected char symbolForCell(CellType[][] cells, int x, int y) {
        if (cells[y][x] == CellType.WALL) {
            return MazeUtils.selectUnicodeWallSymbol(cells, x, y);
        }
        return cells[y][x].symbol();
    }
}
