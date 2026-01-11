package dev.cheercode;

import dev.cheercode.board.UnitBoard;
import dev.cheercode.factory.boardfactory.BoardFactory;
import dev.cheercode.factory.boardfactory.TestBoardFactory;
import dev.cheercode.factory.rendererfactory.ColorRendererFactory;
import dev.cheercode.factory.rendererfactory.RendererFactory;

public class ColorMain {
    public static void main(String[] args) {
        BoardFactory boardFactory = new TestBoardFactory();
        UnitBoard board = boardFactory.create();

        RendererFactory rendererFactory = new ColorRendererFactory();

        Game.RendererPool rendererPool = rendererFactory.create();
        Game game = new Game(board, rendererPool);
        game.start();
    }
}