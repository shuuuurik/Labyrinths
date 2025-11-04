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
        return cells;
    }

    public WallStyle wallStyle() {
        return wallStyle;
    }
}
