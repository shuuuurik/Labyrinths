package academy;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.generator.Generator;
import academy.maze.generator.impl.DfsGenerator;
import academy.maze.generator.impl.PrimGenerator;
import academy.maze.renderer.MazeRenderer;
import academy.maze.solver.Solver;
import academy.maze.solver.impl.AStarSolver;
import academy.maze.solver.impl.DijkstraSolver;
import academy.utils.MazeReader;
import academy.utils.OutputWriter;
import academy.utils.SurfaceApplier;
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
public class Application implements Runnable {

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {}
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

    @Option(
            names = {"-s", "--surfaces"},
            description = "Add surfaces to the maze (optional, else no surfaces")
    private boolean withSurfaces;

    @Option(
            names = {"-p", "--pretty"},
            description = "Render maze using Unicode pseudographics (optional)")
    private boolean pretty;

    @Override
    public Integer call() {
        String content;
        try {
            final Generator generator = selectGenerator(algorithm);
            Maze maze = generator.generate(width, height);
            if (withSurfaces) {
                maze = SurfaceApplier.applySurfaces(maze);
            }
            content = MazeRenderer.render(maze, pretty);
        } catch (Exception e) {
            content = e.getMessage();
        }

        return OutputWriter.write(content, output);
    }

    private Generator selectGenerator(String algorithm) {
        return switch (algorithm.toLowerCase()) {
            case "dfs" -> DfsGenerator.INSTANCE;
            case "prim" -> PrimGenerator.INSTANCE;
            default -> throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        };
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
        String content;
        try {
            final Solver solver = selectSolver(algorithm);
            final Point startPoint = parsePoint(start);
            final Point endPoint = parsePoint(end);
            final Maze maze = MazeReader.fromFile(file);
            final Path path = solver.solve(maze, startPoint, endPoint);
            content = path.isEmpty() ? "Path not found" : MazeRenderer.renderWithPath(maze, path);
        } catch (Exception e) {
            content = e.getMessage();
        }

        return OutputWriter.write(content, output);
    }

    private Solver selectSolver(String algorithm) {
        return switch (algorithm.toLowerCase()) {
            case "dijkstra" -> DijkstraSolver.INSTANCE;
            case "astar" -> AStarSolver.INSTANCE;
            default -> throw new IllegalArgumentException("Unknown solver: " + algorithm);
        };
    }

    private Point parsePoint(String s) {
        if (!s.matches("\\d+,\\d+")) {
            throw new IllegalArgumentException("Invalid point format: " + s + ", expected format: x,y");
        }
        String[] parts = s.split(",");
        int x = Integer.parseInt(parts[0].trim());
        int y = Integer.parseInt(parts[1].trim());
        return new Point(x, y);
    }
}
