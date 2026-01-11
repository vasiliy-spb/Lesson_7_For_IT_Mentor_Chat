package dev.cheercode.factory.rendererfactory;

import dev.cheercode.Game;
import dev.cheercode.renderer.Renderer;
import dev.cheercode.renderer.regular.ConsoleLoseRenderer;
import dev.cheercode.renderer.regular.ConsoleRenderer;
import dev.cheercode.renderer.regular.ConsoleWonRenderer;

public class RegularRendererFactory implements RendererFactory {
    @Override
    public Game.RendererPool create() {
        Renderer normal = new ConsoleRenderer();
        Renderer won = new ConsoleWonRenderer();
        Renderer lose = new ConsoleLoseRenderer();
        return new Game.RendererPool(normal, won, lose);
    }
}
