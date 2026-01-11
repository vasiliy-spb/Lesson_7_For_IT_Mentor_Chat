package dev.cheercode;

import dev.cheercode.board.UnitBoard;
import dev.cheercode.factory.boardfactory.BoardFactory;
import dev.cheercode.factory.boardfactory.CustomBoardFactory;
import dev.cheercode.factory.boardfactory.TestBoardFactory;
import dev.cheercode.factory.rendererfactory.ColorRendererFactory;
import dev.cheercode.factory.rendererfactory.RendererFactory;

public class CustomColorMain {
    public static void main(String[] args) {
        int height = 16;
        int width = 16;
        int bombCount = 10;
        BoardFactory boardFactory = new CustomBoardFactory(height, width, bombCount);
        UnitBoard board = boardFactory.create();

        RendererFactory rendererFactory = new ColorRendererFactory();

        Game.RendererPool rendererPool = rendererFactory.create();
        Game game = new Game(board, rendererPool);
        game.start();
    }
}