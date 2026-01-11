package dev.cheercode;

import dev.cheercode.board.Coordinates;
import dev.cheercode.board.UnitBoard;
import dev.cheercode.dialog.CoordinatesDialog;
import dev.cheercode.dialog.Dialog;
import dev.cheercode.renderer.Renderer;

public class Game {
    private static final String GAME_TITLE = """
            =====================================================================================
            |                                      С А П Ё Р                                    |
            =====================================================================================
            """;
    private static final String TITLE = "Введите ваш ход (row-column): ";
    private static final String ERROR_MESSAGE = "Неправильный ввод.";
    private final UnitBoard board;
    private final RendererPool rendererPool;
    private final BoardOpener boardOpener;
    private final ResultAnalyzer resultAnalyzer;
    private final Dialog<Coordinates> coordinatesDialog;

    public Game(UnitBoard board, RendererPool rendererPool) {
        this.board = board;
        this.rendererPool = rendererPool;
        this.boardOpener = new BoardOpener(board);
        this.resultAnalyzer = new ResultAnalyzer(board);
        int maxRow = board.height() - 1;
        int maxColumn = board.width() - 1;
        this.coordinatesDialog = new CoordinatesDialog(TITLE, ERROR_MESSAGE, maxRow, maxColumn);
    }

    public void start() {
        System.out.println(GAME_TITLE);

        rendererPool.normal.render(board);

        while (true) {
            Coordinates coordinates = coordinatesDialog.input();
            boardOpener.open(coordinates);

            if (resultAnalyzer.isWon()) {
                rendererPool.won.render(board);
                System.out.println("Вы выиграли!");
                return;
            }
            if (resultAnalyzer.isLose()) {
                rendererPool.lose.render(board);
                System.out.println("Вы проиграли..");
                return;
            }

            rendererPool.normal.render(board);
        }
    }

    public static final class RendererPool {
        public Renderer normal;
        public Renderer won;
        public Renderer lose;

        public RendererPool(Renderer normal, Renderer won, Renderer lose) {
            this.normal = normal;
            this.won = won;
            this.lose = lose;
        }
    }
}
