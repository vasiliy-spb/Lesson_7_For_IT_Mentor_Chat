package dev.cheercode.renderer.color;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.renderer.ConsoleColor;
import dev.cheercode.renderer.regular.ConsoleRenderer;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Marker;
import dev.cheercode.unit.Unit;

public class ColorConsoleRenderer extends ConsoleRenderer {
    private static final ConsoleColor BOMB_COLOR = ConsoleColor.BLACK;
    private static final ConsoleColor FIRST_LEVEL_COLOR = ConsoleColor.GREEN;
    private static final ConsoleColor SECOND_LEVEL_COLOR = ConsoleColor.BLUE;
    private static final ConsoleColor THIRD_LEVEL_COLOR = ConsoleColor.RED;
    private static final int FIRST_LEVEL_NUMBER = 1;
    private static final int SECOND_LEVEL_NUMBER = 2;
    private static final int THIRD_LEVEL_NUMBER = 8;

    protected String toColorCode(Unit unit) {
        if (unit instanceof Bomb bomb) {
            if (bomb.isExploded()) {
                return BOMB_COLOR.getCode();
            }
            return ConsoleColor.RESET.getCode();
        }
        if (unit instanceof Marker marker) {
            int number = marker.getNumber();
            if (number <= FIRST_LEVEL_NUMBER) {
                return FIRST_LEVEL_COLOR.getCode();
            }
            if (number <= SECOND_LEVEL_NUMBER) {
                return SECOND_LEVEL_COLOR.getCode();
            }
            if (number <= THIRD_LEVEL_NUMBER) {
                return THIRD_LEVEL_COLOR.getCode();
            }
        }

        throw new IllegalArgumentException("Illegal unit: " + unit);
    }

    @Override
    protected String getSprite(UnitBoard board, Coordinates coordinates) {
        if (board.isEmpty(coordinates)) {
            return super.getSprite(board, coordinates);
        }
        Unit unit = board.get(coordinates);
        String colorCode = toColorCode(unit);
        String sprite = super.getSprite(board, coordinates);
        return colorCode + sprite + ConsoleColor.RESET.getCode();
    }
}
