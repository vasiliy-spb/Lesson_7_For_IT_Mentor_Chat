package dev.cheercode.dialog;

import dev.cheercode.board.Coordinates;

import java.util.Scanner;

public class CoordinatesDialog implements Dialog<Coordinates> {
    private final String title;
    private final String errorMessage;
    private final int maxRow;
    private final int maxColumn;
    private final Scanner scanner;

    public CoordinatesDialog(String title, String errorMessage, int maxRow, int maxColumn) {
        this.title = title;
        this.errorMessage = errorMessage;
        this.maxRow = maxRow;
        this.maxColumn = maxColumn;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Coordinates input() {
        while (true) {
            System.out.println(title);

            String address = scanner.nextLine();

            try {
                Coordinates coordinates = toCoordinates(address);
                if (isValidCoordinates(coordinates)) {
                    return coordinates;
                }
            } catch (IllegalArgumentException ignored) {
            }

            System.out.println(errorMessage);
        }
    }

    private Coordinates toCoordinates(String address) {
        String[] parts = address.trim().split("-");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Illegal address: " + address);
        }
        int row = Integer.parseInt(parts[0]);
        int column = Integer.parseInt(parts[1]);
        return new Coordinates(row, column);
    }

    private boolean isValidCoordinates(Coordinates coordinates) {
        return coordinates.row() >= 0 && coordinates.row() <= maxRow && coordinates.column() >= 0 && coordinates.column() <= maxColumn;
    }
}
