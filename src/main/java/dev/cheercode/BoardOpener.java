package dev.cheercode;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.unit.Bomb;
import dev.cheercode.unit.Marker;
import dev.cheercode.unit.Unit;

import java.util.*;

public class BoardOpener {
    private static final List<Coordinates> SHIFT_COORDINATES = List.of(
            new Coordinates(-1, -1),
            new Coordinates(-1, 0),
            new Coordinates(-1, 1),
            new Coordinates(0, -1),
            new Coordinates(0, 1),
            new Coordinates(1, -1),
            new Coordinates(1, 0),
            new Coordinates(1, 1)
    );

    private final UnitBoard board;

    public BoardOpener(UnitBoard board) {
        this.board = board;
    }

    public void open(Coordinates coordinates) {
        if (!board.isEmpty(coordinates)) {
            Unit unit = board.get(coordinates);
            if (unit instanceof Bomb bomb) {
                bomb.detonate();
            }
            return;
        }
        int bombNear = calculateBombNear(coordinates);

        if (bombNear == 0) {
            cascadeOpen(coordinates);
        }

        Unit unit = new Marker(bombNear);
        board.put(unit, coordinates);
    }

    private void cascadeOpen(Coordinates coordinates) {
        Set<Coordinates> visited = new HashSet<>();
        Queue<Coordinates> queue = new ArrayDeque<>();
        queue.offer(coordinates);

        while (!queue.isEmpty()) {
            Coordinates current = queue.poll();

            int bombNear = calculateBombNear(current);
            Unit unit = new Marker(bombNear);
            board.put(unit, current);
            visited.add(current);

            if (bombNear == 0) {
                for (Coordinates near : getNearCoordinates(current)) {
                    if (!visited.contains(near)) {
                        queue.offer(near);
                    }
                }
            }
        }
    }

    public List<Coordinates> getNearCoordinates(Coordinates coordinates) {
        List<Coordinates> nearCoordinates = new ArrayList<>();
        for (Coordinates shift : SHIFT_COORDINATES) {
            Coordinates near = sum(coordinates, shift);
            if (board.isWithIn(near)) {
                nearCoordinates.add(near);
            }
        }
        return nearCoordinates;
    }


    private int calculateBombNear(Coordinates coordinates) {
        int countBomb = 0;
        for (Coordinates near : getNearCoordinates(coordinates)) {
            if (hasBomb(near)) {
                countBomb++;
            }
        }
        return countBomb;
    }

    private boolean hasBomb(Coordinates near) {
        return !board.isEmpty(near) && board.get(near) instanceof Bomb;
    }

    private static Coordinates sum(Coordinates first, Coordinates second) {
        return new Coordinates(first.row() + second.row(), first.column() + second.column());
    }
}
