package academy.maze.dto;

import java.util.Arrays;
import java.util.Map;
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
            Arrays.stream(values()).collect(Collectors.toMap(CellType::symbol, e -> e));

    /** Возвращает тип ячейки по символу. */
    public static CellType fromSymbol(char ch) {
        CellType type = BY_SYMBOL.get(ch);
        if (type == null) {
            throw new IllegalArgumentException();
        }
        return type;
    }
}
