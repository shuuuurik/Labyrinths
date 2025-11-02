package academy;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.impl.DfsGenerator;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(
        name = "maze-app",
        description = "Maze generator and solver CLI application.",
        version = "1.0",
        subcommands = {GenerateCommand.class, SolveCommand.class},
        mixinStandardHelpOptions = true)
public class Application {
    //    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    //    @Override
    //    public void run() {
    //        LOGGER.atInfo().addKeyValue("config", config).log("Config content");
    //
    //        // ... logic
    //    }
}

@Command(name = "generate", description = "Generate a maze with specified algorithm and dimensions.")
class GenerateCommand implements Callable<Integer> {
    @Option(
            names = {"-a", "--algorithm"},
            required = true,
            description = "Algorithm: dfs or prim")
    private String algorithm;

    @Option(
            names = {"-w", "--width"},
            required = true,
            description = "Width of the maze (cells)")
    private int width;

    @Option(
            names = {"-h", "--height"},
            required = true,
            description = "Height of the maze (cells)")
    private int height;

    @Option(
            names = {"-o", "--output"},
            description = "Output file (optional, else console)")
    private String output;

    @Override
    public Integer call() {
        Generator generator;
        if ("dfs".equalsIgnoreCase(algorithm)) {
            generator = DfsGenerator.INSTANCE;
        } else if ("prim".equalsIgnoreCase(algorithm)) {
            // TODO: Implement PrimGenerator
            throw new UnsupportedOperationException("Not implemented yet");
        } else {
            throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        }

        Maze maze = generator.generate(width, height);
        String renderedMaze = renderMaze(maze);

        if (output != null) {
            try (BufferedWriter writer = Files.newBufferedWriter(Path.of(output), StandardCharsets.UTF_8)) {
                writer.write(renderedMaze);
            } catch (IOException e) {
                System.err.println("Error writing file: " + e.getMessage());
                return 1;
            }
        } else {
            System.out.println(renderedMaze);
        }
        return 0;
    }

    private String renderMaze(Maze maze) {
        CellType[][] cells = maze.cells();
        StringBuilder sb = new StringBuilder();
        for (CellType[] row : cells) {
            for (CellType cell : row) {
                sb.append(cell == CellType.WALL ? "#" : " ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

@Command(name = "solve", description = "Solve a maze with specified algorithm and points.")
class SolveCommand implements Callable<Integer> {

    @Option(
            names = {"-a", "--algorithm"},
            required = true,
            description = "Algorithm: astar or dijkstra")
    private String algorithm;

    @Option(
            names = {"-f", "--file"},
            required = true,
            description = "Input maze file")
    private String file;

    @Option(
            names = {"-s", "--start"},
            required = true,
            description = "Start point: x,y")
    private String start;

    @Option(
            names = {"-e", "--end"},
            required = true,
            description = "End point: x,y")
    private String end;

    @Option(
            names = {"-o", "--output"},
            description = "Output file (optional, else console)")
    private String output;

    @Override
    public Integer call() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
