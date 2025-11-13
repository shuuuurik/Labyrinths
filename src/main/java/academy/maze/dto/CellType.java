package academy.maze.dto;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Тип ячейки в лабиринте. WALL - стена, остальные — проход с разной стоимостью.. */
public enum CellType {
    WALL(Integer.MAX_VALUE, '#'), // непроходимо
    PATH(1, ' '), // обычный путь
    COIN(0, '©'), // монетка — бонус
    SAND(2, '▒'), // песок
    SWAMP(3, '≈'), // болото
    ;

    private final int cost;
    private final char symbol;

    CellType(int cost, char symbol) {
        this.cost = cost;
        this.symbol = symbol;
    }

    public int cost() {
        return cost;
    }

    public char symbol() {
        return symbol;
    }

    public boolean isPassable() {
        return this != WALL;
    }

    private static final Map<Character, CellType> BY_SYMBOL =
            Arrays.stream(values()).collect(Collectors.toMap(CellType::symbol, Function.identity()));

    // Все Unicode-символы стен, чтобы читать "красивые" Unicode лабиринты
    private static final Set<Character> WALL_UNICODE_SYMBOLS =
            Set.of('╶', '╴', '╷', '╵', '─', '│', '┌', '┐', '└', '┘', '┬', '┴', '├', '┤', '┼');

    /** Возвращает true, если символ является unicode-символом стены. */
    public static boolean isUnicodeWallSymbol(char ch) {
        return WALL_UNICODE_SYMBOLS.contains(ch);
    }

    /** Возвращает тип ячейки по символу. */
    public static CellType fromSymbol(char ch) {
        CellType type = BY_SYMBOL.get(ch);
        if (type != null) {
            return type;
        }
        if (WALL_UNICODE_SYMBOLS.contains(ch)) {
            return WALL;
        }
        throw new IllegalArgumentException("Unknown cell symbol: '" + ch + "'");
    }
}
