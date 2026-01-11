package dev.cheercode;

import dev.cheercode.board.UnitBoard;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Unit;

public class ResultAnalyzer {
    private final UnitBoard board;

    public ResultAnalyzer(UnitBoard board) {
        this.board = board;
    }

    public boolean isWon() {
        int unitCount = board.values().size();
        int height = board.height();
        int width = board.width();
        int boardSize = height * width;
        return unitCount == boardSize;
    }

    public boolean isLose() {
        for (Unit unit : board.values()) {
            if (unit instanceof Bomb bomb) {
                if (bomb.isExploded()) {
                    return true;
                }
            }
        }
        return false;
    }
}
