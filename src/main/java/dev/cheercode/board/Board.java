package dev.cheercode.board;

import java.util.List;

public interface Board<T> {
    T get(Coordinates coordinates);

    void put(T value, Coordinates coordinates);

    T remove(Coordinates coordinates);

    List<T> values();

    boolean isEmpty(Coordinates coordinates);

    Coordinates getCoordinates(T value);

    boolean isWithIn(Coordinates coordinates);

    int height();

    int width();
}
