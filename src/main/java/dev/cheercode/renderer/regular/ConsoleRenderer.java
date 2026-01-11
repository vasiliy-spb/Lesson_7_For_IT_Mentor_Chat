package dev.cheercode.renderer.regular;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.renderer.Renderer;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Marker;
import dev.cheercode.unit.Unit;

public class ConsoleRenderer implements Renderer {
    private static final String SPRITE_TEMPLATE = " %s ";
    private static final String BOMB = " * ";
    private static final String EMPTY = "   ";
    private static final String CLOSED = " . ";

    @Override
    public void render(UnitBoard board) {
        int height = board.height();
        int width = board.width();
        printIndexes(width);
        printHorizontalBorder(width);

        for (int row = 0; row < height; row++) {
            System.out.printf("%2d |", row);
            for (int column = 0; column < width; column++) {
                Coordinates current = new Coordinates(row, column);
                String sprite = getSprite(board, current);
                System.out.print(sprite);
            }
            System.out.println("|");
        }

        printHorizontalBorder(width);
    }

    private void printIndexes(int width) {
        System.out.print("    ");
        for (int column = 0; column < width; column++) {
            System.out.printf("%2d ", column);
        }
        System.out.println();
    }

    private void printHorizontalBorder(int width) {
        System.out.print("   +");
        for (int column = 0; column < width; column++) {
            System.out.print("---");
        }
        System.out.println("+");
    }

    protected String getSprite(UnitBoard board, Coordinates coordinates) {
        if (board.isEmpty(coordinates)) {
            return CLOSED;
        }
        Unit unit = board.get(coordinates);
        if (unit instanceof Bomb bomb) {
            if (bomb.isExploded()) {
                return BOMB;
            }
            return CLOSED;
        }
        if (unit instanceof Marker marker) {
            if (marker.getNumber() == 0) {
                return EMPTY;
            }
            return SPRITE_TEMPLATE.formatted(marker.getNumber());
        }
        throw new IllegalArgumentException("Illegal unit: " + unit);
    }
}
