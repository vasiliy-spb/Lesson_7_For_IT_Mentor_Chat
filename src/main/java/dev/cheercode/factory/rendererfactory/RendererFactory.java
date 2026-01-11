package dev.cheercode.factory.rendererfactory;

import dev.cheercode.Game;

public interface RendererFactory {
    Game.RendererPool create();
}
