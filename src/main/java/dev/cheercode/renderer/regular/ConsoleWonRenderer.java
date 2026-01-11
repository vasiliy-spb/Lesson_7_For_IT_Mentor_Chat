package dev.cheercode.renderer.regular;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Unit;

public class ConsoleWonRenderer extends ConsoleRenderer {
    private static final String BOMB = " ▶ ";

    @Override
    protected String getSprite(UnitBoard board, Coordinates coordinates) {
        Unit unit = board.get(coordinates);
        if (unit instanceof Bomb bomb) {
            return BOMB;
        }
        return super.getSprite(board, coordinates);
    }
}
