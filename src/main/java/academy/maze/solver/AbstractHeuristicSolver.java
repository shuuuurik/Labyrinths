package academy.maze.solver;

import academy.maze.dto.CellType;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.utils.MazeUtils;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractHeuristicSolver extends AbstractSolver {

    @Override
    protected @NotNull Path solveInternal(CellType[][] cells, Point start, Point end) {
        final int rows = cells.length;
        final int cols = cells[0].length;
        final int[][] dist = new int[rows][cols];
        Arrays.stream(dist).forEach(row -> Arrays.fill(row, Integer.MAX_VALUE));
        final Point[][] prev = new Point[rows][cols];

        final PriorityQueue<Node> minHeap = new PriorityQueue<>(Comparator.comparingInt(n -> n.priority));
        dist[start.y()][start.x()] = 0;
        minHeap.offer(new Node(start, 0, 0));

        while (!minHeap.isEmpty()) {
            final Node current = minHeap.poll();
            final int x = current.point.x();
            final int y = current.point.y();
            final int d = current.d;

            if (d > dist[y][x]) continue; // устаревшая запись, игнорируем
            if (current.point.equals(end)) {
                return reconstructPath(prev, dist, end);
            }

            for (int[] dir : DIRECTIONS) {
                final int newX = x + dir[0];
                final int newY = y + dir[1];
                final Point neighbor = new Point(newX, newY);
                if (!MazeUtils.isValidPathCell(cells, neighbor, rows, cols)) continue;

                final int newDist = d + cells[newY][newX].cost();
                if (newDist < dist[newY][newX]) {
                    dist[newY][newX] = newDist;
                    prev[newY][newX] = current.point;
                    final int h = heuristic(neighbor, end);
                    minHeap.offer(new Node(neighbor, newDist + h, newDist));
                }
            }
        }
        return Path.empty();
    }

    /** Эвристика: переопределяется в потомках */
    protected abstract int heuristic(Point a, Point b);

    private record Node(Point point, int priority, int d) {}
}
