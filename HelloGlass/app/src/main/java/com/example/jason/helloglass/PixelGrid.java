package com.example.jason.helloglass;

/** A row-major drawing with a single cursor for the Glass touchpad. */
final class PixelGrid {
    static final int SIDE = 4;
    static final int SIZE = SIDE * SIDE;

    private final boolean[] cells;
    private int cursor;

    PixelGrid(boolean[] saved, int position) {
        cells = saved != null && saved.length == SIZE ? saved.clone() : new boolean[SIZE];
        cursor = position >= 0 && position < SIZE ? position : 0;
    }

    int position() {
        return cursor;
    }

    boolean painted(int index) {
        return cells[index];
    }

    boolean[] snapshot() {
        return cells.clone();
    }

    void next() {
        cursor = (cursor + 1) % SIZE;
    }

    void previous() {
        cursor = (cursor + SIZE - 1) % SIZE;
    }

    void toggle() {
        cells[cursor] = !cells[cursor];
    }
}
