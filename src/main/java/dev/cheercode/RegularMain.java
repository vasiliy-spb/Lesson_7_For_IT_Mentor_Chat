package dev.cheercode;

import dev.cheercode.board.UnitBoard;
import dev.cheercode.factory.boardfactory.BoardFactory;
import dev.cheercode.factory.boardfactory.TestBoardFactory;
import dev.cheercode.factory.rendererfactory.RegularRendererFactory;
import dev.cheercode.factory.rendererfactory.RendererFactory;

public class RegularMain {
    public static void main(String[] args) {
        BoardFactory boardFactory = new TestBoardFactory();
        UnitBoard board = boardFactory.create();

        RendererFactory rendererFactory = new RegularRendererFactory();

        Game.RendererPool rendererPool = rendererFactory.create();
        Game game = new Game(board, rendererPool);
        game.start();
    }
}