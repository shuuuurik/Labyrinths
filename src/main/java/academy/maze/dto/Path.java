package academy.maze.dto;

/**
 * Путь в лабиринте. Точки в лабиринте находятся в порядке следования. Первой точкой является стартовая, последней —
 * финишная.
 *
 * @param points координаты точек пути.
 */
public record Path(Point[] points, int totalCost) {

    public static Path empty() {
        return new Path(new Point[0], Integer.MAX_VALUE);
    }

    public boolean isEmpty() {
        return points.length == 0;
    }
}
