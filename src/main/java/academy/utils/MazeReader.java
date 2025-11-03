package academy.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Утилита для чтения лабиринтов из файлов. */
public final class MazeReader {

    private MazeReader() {}

    /**
     * Читает лабиринт из файла и преобразует его в объект {@link Maze}.
     *
     * @param filePath путь к файлу с лабиринтом
     * @return объект {@link Maze}, соответствующий содержимому файла
     * @throws IllegalArgumentException если файл пуст или содержит некорректные данные
     */
    public static Maze fromFile(String filePath) {
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("Maze file is empty");
            }

            int rows = lines.size();
            int cols = lines.getFirst().length();
            CellType[][] cells = new CellType[rows][cols];

            for (int y = 0; y < rows; y++) {
                String line = lines.get(y);
                if (line.length() != cols) {
                    throw new IllegalArgumentException("All rows must have the same length");
                }
                for (int x = 0; x < cols; x++) {
                    char c = line.charAt(x);
                    cells[y][x] = switch (c) {
                        case '#' -> CellType.WALL;
                        case ' ', '.', 'O', 'X' -> CellType.PATH;
                        default -> throw new IllegalArgumentException("Invalid character in maze: " + c);
                    };
                }
            }
            return new Maze(cells);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error reading maze file: " + filePath + "\n" + e.getMessage(), e);
        }
    }
}
