package dev.cheercode.renderer.color;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.renderer.ConsoleColor;
import dev.cheercode.renderer.regular.ConsoleRenderer;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Unit;

public class ColorConsoleLoseRenderer extends ColorConsoleRenderer {
    private static final ConsoleColor BOMB_EXPLODED_COLOR = ConsoleColor.BLACK;
    private static final ConsoleColor BOMB_COLOR = ConsoleColor.RED;
    private static final ConsoleColor BOMB_BACKGROUND = ConsoleColor.RED_BACKGROUND;
    private static final String BOMB = " * ";
    private static final String EXPLODED_BOMB = BOMB;

    @Override
    protected String toColorCode(Unit unit) {
        if (unit instanceof Bomb bomb) {
            if (bomb.isExploded()) {
                String color = BOMB_EXPLODED_COLOR.getCode();
                String backgroundColor = BOMB_BACKGROUND.getCode();
                return color + backgroundColor;
            }
            return BOMB_COLOR.getCode();
        }
        return super.toColorCode(unit);
    }

    @Override
    protected String getSprite(UnitBoard board, Coordinates coordinates) {
        Unit unit = board.get(coordinates);
        if (unit instanceof Bomb bomb) {
            if (bomb.isExploded()) {
                String colorCode = toColorCode(bomb);
                return colorCode + EXPLODED_BOMB + ConsoleColor.RESET.getCode();
            }
            String colorCode = toColorCode(bomb);
            return colorCode + BOMB + ConsoleColor.RESET.getCode();
        }
        return super.getSprite(board, coordinates);
    }
}
