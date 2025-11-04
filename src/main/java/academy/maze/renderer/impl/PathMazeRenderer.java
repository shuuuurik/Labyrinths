package academy.maze.renderer.impl;

import academy.maze.dto.CellType;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.dto.WallStyle;
import academy.maze.renderer.AbstractMazeRenderer;
import academy.utils.MazeUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Рендерит лабиринт с отображением пути в строковом формате */
public class PathMazeRenderer extends AbstractMazeRenderer {

    private final Set<Point> path;
    private final Point start;
    private final Point end;
    private final WallStyle wallStyle;

    public PathMazeRenderer(Path path, WallStyle style) {
        this.path = new HashSet<>(List.of(path.points()));
        this.start = path.points()[0];
        this.end = path.points()[path.points().length - 1];
        this.wallStyle = style;
    }

    @Override
    protected char symbolForCell(CellType[][] cells, int x, int y) {
        Point p = new Point(x, y);
        if (p.equals(start)) return 'O';
        if (p.equals(end)) return 'X';
        if (path.contains(p)) return '.';
        CellType cell = cells[y][x];
        if (cell == CellType.WALL && wallStyle == WallStyle.UNICODE) {
            return MazeUtils.selectUnicodeWallSymbol(cells, x, y);
        }
        return cell.symbol();
    }
}
