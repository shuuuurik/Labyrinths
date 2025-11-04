package academy.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.Random;

public final class SurfaceApplier {

    private static final Random RANDOM = new Random();

    private SurfaceApplier() {}

    /** Применяет случайные поверхности к проходимым ячейкам лабиринта. */
    public static Maze applySurfaces(Maze maze) {
        final CellType[][] cells = maze.cells();
        final int rows = cells.length;
        final int cols = cells[0].length;

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                final CellType current = cells[y][x];
                if (current == CellType.WALL) continue;

                double r = RANDOM.nextDouble();
                if (r < 0.1) {
                    cells[y][x] = CellType.COIN;
                } else if (r < 0.35) {
                    cells[y][x] = CellType.SAND;
                } else if (r < 0.6) {
                    cells[y][x] = CellType.SWAMP;
                } else {
                    cells[y][x] = CellType.PATH;
                }
            }
        }
        return new Maze(cells);
    }
}
