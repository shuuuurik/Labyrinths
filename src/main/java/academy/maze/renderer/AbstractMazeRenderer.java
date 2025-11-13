package academy.maze.renderer;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;

public abstract class AbstractMazeRenderer {

    /** Рендерит лабиринт в строковом формате */
    public final String render(Maze maze) {
        CellType[][] cells = maze.cells();
        final int rows = cells.length;
        final int cols = cells[0].length;

        final StringBuilder sb = new StringBuilder();

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                sb.append(symbolForCell(cells, x, y));
            }
            sb.append(System.lineSeparator());
        }

        return sb.toString();
    }

    /** Возвращает символ, который нужно нарисовать в этой клетке */
    protected abstract char symbolForCell(CellType[][] cells, int x, int y);
}
