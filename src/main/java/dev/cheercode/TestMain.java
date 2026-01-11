package dev.cheercode;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.dialog.CoordinatesDialog;
import dev.cheercode.dialog.Dialog;
import dev.cheercode.factory.boardfactory.BoardFactory;
import dev.cheercode.factory.boardfactory.TestBoardFactory;
import dev.cheercode.renderer.regular.ConsoleRenderer;
import dev.cheercode.renderer.Renderer;

public class TestMain {
    public static void main(String[] args) {
        BoardFactory boardFactory = new TestBoardFactory();

        UnitBoard board = boardFactory.create();

        Renderer renderer = new ConsoleRenderer();
        renderer.render(board);

        BoardOpener boardOpener = new BoardOpener(board);

        ResultAnalyzer resultAnalyzer = new ResultAnalyzer(board);

        String title = "Введите ваш ход (row-column): ";
        String errorMessage = "Неправильный ввод.";
        int maxRow = board.height() - 1;
        int maxColumn = board.width() - 1;
        Dialog<Coordinates> coordinatesDialog = new CoordinatesDialog(title, errorMessage, maxRow, maxColumn);

        while (true) {
            Coordinates coordinates = coordinatesDialog.input();
            boardOpener.open(coordinates);
            renderer.render(board);

            if (resultAnalyzer.isWon()) {
                System.out.println("Вы выиграли!");
                return;
            }
            if (resultAnalyzer.isLose()) {
                System.out.println("Вы проиграли..");
                return;
            }
        }

    }
}