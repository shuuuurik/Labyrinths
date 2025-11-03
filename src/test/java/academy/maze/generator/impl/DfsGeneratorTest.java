package academy.maze.generator.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

public class DfsGeneratorTest {

    private final DfsGenerator generator = DfsGenerator.INSTANCE;

    @Test
    void generate_1x1_createsSingleCellMaze() {
        Maze maze = generator.generate(1, 1);

        CellType[][] cells = maze.cells();
        assertEquals(3, cells.length);
        assertEquals(3, cells[0].length);

        // Центр — PATH
        assertEquals(CellType.PATH, cells[1][1]);

        // Все остальные — WALL
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                if (y == 1 && x == 1) continue;
                assertEquals(CellType.WALL, cells[y][x]);
            }
        }
    }

    @Test
    void generate_negativeDimensions_throwException() {
        assertThrows(IllegalArgumentException.class, () -> generator.generate(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(2, -1));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(0, 0));
    }

    @Test
    void generate_outerBorder_isAllWalls() {
        Maze maze = generator.generate(3, 3);
        CellType[][] cells = maze.cells();

        int rows = cells.length;
        int cols = cells[0].length;

        // Верхняя и нижняя строка
        for (int x = 0; x < cols; x++) {
            assertEquals(CellType.WALL, cells[0][x]);
            assertEquals(CellType.WALL, cells[rows - 1][x]);
        }

        // Левая и правая колонка (кроме углов, уже проверены)
        for (int y = 1; y < rows - 1; y++) {
            assertEquals(CellType.WALL, cells[y][0]);
            assertEquals(CellType.WALL, cells[y][cols - 1]);
        }
    }

    @RepeatedTest(5)
    void generate_nonTrivialMaze_hasMultiplePathCells() {
        Maze maze = generator.generate(5, 4);
        CellType[][] cells = maze.cells();

        int pathCount = 0;
        for (CellType[] row : cells) {
            for (CellType c : row) {
                if (c == CellType.PATH) pathCount++;
            }
        }

        // Убедимся, что есть хотя бы несколько свободных ячеек в лабиринте
        assertTrue(pathCount > 10, "Должно быть хотя бы несколько клеток PATH");
    }
}
