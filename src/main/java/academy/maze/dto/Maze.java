package academy.maze.dto;

/** Лабиринт. */
public final class Maze {
    private final CellType[][] cells;
    private final WallStyle wallStyle;

    public Maze(CellType[][] cells, WallStyle wallStyle) {
        this.cells = cells;
        this.wallStyle = wallStyle;
    }

    // for backward compatibility
    /** @param cells Массив ячеек лабиринта. */
    public Maze(CellType[][] cells) {
        this.cells = cells;
        this.wallStyle = WallStyle.ASCII;
    }

    public CellType[][] cells() {
        CellType[][] copy = new CellType[cells.length][];
        for (int i = 0; i < cells.length; i++) {
            copy[i] = cells[i].clone();
        }
        return copy;
    }

    public WallStyle wallStyle() {
        return wallStyle;
    }
}
