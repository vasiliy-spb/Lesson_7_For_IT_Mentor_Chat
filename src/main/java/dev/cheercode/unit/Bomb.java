package dev.cheercode.unit;

public class Bomb extends Unit {
    private boolean isExploded;

    public boolean isExploded() {
        return isExploded;
    }

    public void detonate() {
        isExploded = true;
    }
}
