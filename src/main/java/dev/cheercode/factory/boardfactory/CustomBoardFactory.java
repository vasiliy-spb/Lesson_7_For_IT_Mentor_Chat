package dev.cheercode.factory.boardfactory;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Unit;

import java.util.Random;
import java.util.WeakHashMap;

public class CustomBoardFactory implements BoardFactory {
    private final int height;
    private final int width;
    private final int countBomb;
    private final Random random;

    public CustomBoardFactory(int height, int width, int countBomb) {
        this.height = height;
        this.width = width;
        this.countBomb = countBomb;
        this.random = new Random();
    }

    @Override
    public UnitBoard create() {
        UnitBoard board = new UnitBoard(height, width);

        for (int i = 0; i < countBomb; i++) {
            Unit unit = new Bomb();
            Coordinates coordinates = getRandomCoordinates(board);

            board.put(unit, coordinates);
        }
        return board;
    }

    private Coordinates getRandomCoordinates(UnitBoard board) {
        while (true) {
            int row = random.nextInt(board.height());
            int column = random.nextInt(board.width());

            Coordinates coordinates = new Coordinates(row, column);
            if (board.isEmpty(coordinates)) {
                return coordinates;
            }
        }
    }
}
