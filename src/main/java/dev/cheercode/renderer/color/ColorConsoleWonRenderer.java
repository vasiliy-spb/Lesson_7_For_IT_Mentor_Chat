package dev.cheercode.renderer.color;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.renderer.ConsoleColor;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Unit;

public class ColorConsoleWonRenderer extends ColorConsoleRenderer {
    private static final ConsoleColor BOMB_COLOR = ConsoleColor.RED;
    private static final String BOMB = " ▶ ";

    @Override
    protected String toColorCode(Unit unit) {
        if (unit instanceof Bomb bomb) {
            return BOMB_COLOR.getCode();
        }
        return super.toColorCode(unit);
    }

    @Override
    protected String getSprite(UnitBoard board, Coordinates coordinates) {
        Unit unit = board.get(coordinates);
        if (unit instanceof Bomb bomb) {
            String colorCode = toColorCode(bomb);
            return colorCode + BOMB + ConsoleColor.RESET.getCode();
        }
        return super.getSprite(board, coordinates);
    }
}
