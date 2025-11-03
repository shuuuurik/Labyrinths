package academy.maze.solver.impl;

import academy.maze.dto.CellType;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.solver.AbstractSolver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import org.jetbrains.annotations.NotNull;

/** Решатель лабиринта, реализующий алгоритм Дейкстры. */
public final class DijkstraSolver extends AbstractSolver {

    // Singleton
    public static final DijkstraSolver INSTANCE = new DijkstraSolver();

    private DijkstraSolver() {}

    @Override
    public @NotNull Path solveInternal(CellType[][] cells, Point start, Point end, int cols, int rows) {
        int[][] dist = new int[rows][cols];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        Point[][] prev = new Point[rows][cols];

        PriorityQueue<Node> minHeap = new PriorityQueue<>(Comparator.comparingInt(n -> n.dist));
        dist[start.y()][start.x()] = 0;
        minHeap.offer(new Node(start, 0));

        while (!minHeap.isEmpty()) {
            final Node current = minHeap.poll();
            final int x = current.point.x();
            final int y = current.point.y();
            final int d = current.dist;

            if (d > dist[y][x]) continue;

            if (current.point.equals(end)) {
                return reconstructPath(prev, end);
            }

            for (int[] dir : DIRECTIONS) {
                final int newX = x + dir[0];
                final int newY = y + dir[1];
                if (isValidPathCell(cells, new Point(newX, newY), rows, cols)) {
                    final int newDist = d + 1;
                    if (newDist < dist[newY][newX]) {
                        dist[newY][newX] = newDist;
                        prev[newY][newX] = current.point;
                        minHeap.offer(new Node(new Point(newX, newY), newDist));
                    }
                }
            }
        }

        return Path.empty();
    }

    private Path reconstructPath(Point[][] prev, Point end) {
        final List<Point> path = new ArrayList<>();
        Point current = end;
        while (current != null) {
            path.add(current);
            current = prev[current.y()][current.x()];
        }
        Collections.reverse(path);
        return new Path(path.toArray(new Point[0]));
    }

    private record Node(Point point, int dist) {}
}
