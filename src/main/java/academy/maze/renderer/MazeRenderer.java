package academy.maze.renderer;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.renderer.impl.PathMazeRenderer;
import academy.maze.renderer.impl.PrettyMazeRenderer;
import academy.maze.renderer.impl.SimpleMazeRenderer;

/** Утилита (фасад) для рендеринга лабиринтов в строковом формате. */
public final class MazeRenderer {

    private MazeRenderer() {}

    /**
     * Рендерит лабиринт в строковом представлении.
     *
     * @param maze лабиринт для рендеринга
     * @param pretty true, если нужно рендерить лабиринт в псевдографике с использованием unicode-символов
     * @return строка, представляющая лабиринт
     */
    public static String render(Maze maze, boolean pretty) {
        AbstractMazeRenderer renderer = pretty ? PrettyMazeRenderer.INSTANCE : SimpleMazeRenderer.INSTANCE;
        return renderer.render(maze);
    }

    /**
     * Рендерит лабиринт с отображением пути в строковом формате.
     *
     * @param maze лабиринт для рендеринга
     * @param path путь, который нужно отобразить
     * @return строка, представляющая лабиринт с путём
     */
    public static String renderWithPath(Maze maze, Path path) {
        return new PathMazeRenderer(path, maze.wallStyle()).render(maze);
    }
}
