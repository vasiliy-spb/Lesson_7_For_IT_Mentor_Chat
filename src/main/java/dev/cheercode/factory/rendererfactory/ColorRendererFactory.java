package dev.cheercode.factory.rendererfactory;

import dev.cheercode.Game;
import dev.cheercode.renderer.Renderer;
import dev.cheercode.renderer.color.ColorConsoleLoseRenderer;
import dev.cheercode.renderer.color.ColorConsoleRenderer;
import dev.cheercode.renderer.color.ColorConsoleWonRenderer;

public class ColorRendererFactory implements RendererFactory {
    @Override
    public Game.RendererPool create() {
        Renderer normal = new ColorConsoleRenderer();
        Renderer won = new ColorConsoleWonRenderer();
        Renderer lose = new ColorConsoleLoseRenderer();
        return new Game.RendererPool(normal, won, lose);
    }
}
