package dev.cheercode.factory.boardfactory;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.unit.Bomb;

public class TestBoardFactory implements BoardFactory {
    @Override
    public UnitBoard create() {
        UnitBoard board = new UnitBoard(4, 4);

        board.put(new Bomb(), new Coordinates(0, 3));
        board.put(new Bomb(), new Coordinates(2, 3));
        board.put(new Bomb(), new Coordinates(3, 2));
        board.put(new Bomb(), new Coordinates(3, 3));
        return board;
    }
}
