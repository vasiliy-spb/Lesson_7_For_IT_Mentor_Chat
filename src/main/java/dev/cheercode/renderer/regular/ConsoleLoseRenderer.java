package dev.cheercode.renderer.regular;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Unit;

public class ConsoleLoseRenderer extends ConsoleRenderer {
    private static final String BOMB = " * ";
    private static final String EXPLODED_BOMB = "(*)";

    @Override
    protected String getSprite(UnitBoard board, Coordinates coordinates) {
        Unit unit = board.get(coordinates);
        if (unit instanceof Bomb bomb) {
            if (bomb.isExploded()) {
                return EXPLODED_BOMB;
            }
            return BOMB;
        }
        return super.getSprite(board, coordinates);
    }
}
