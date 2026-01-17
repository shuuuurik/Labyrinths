package academy.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.WallStyle;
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
     * @throws IllegalArgumentException если файл пуст или содержит некорректные символы
     */
    public static Maze fromFile(String filePath) {
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("Maze file is empty");
            }
            boolean hasUnicodeWall = false;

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
                    if (CellType.isUnicodeWallSymbol(c)) {
                        hasUnicodeWall = true;
                    }
                    try {
                        cells[y][x] = CellType.fromSymbol(c);
                    } catch (IllegalArgumentException e) {
                        throw new IllegalArgumentException("Invalid symbol '" + c + "' at (" + x + ", " + y + ")");
                    }
                }
            }
            return new Maze(cells, hasUnicodeWall ? WallStyle.UNICODE : WallStyle.ASCII);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error reading maze file: " + filePath + "\n" + e.getMessage(), e);
        }
    }
}
