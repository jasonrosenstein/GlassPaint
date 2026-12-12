package com.example.jason.helloglass;

public final class PixelGridTest {
    public static void main(String[] args) {
        PixelGrid grid = new PixelGrid(null, 0);
        for (int i = 0; i < PixelGrid.SIZE; i++) {
            check(grid.position() == i, "forward traversal");
            check(!grid.painted(i), "initially blank");
            grid.toggle();
            check(grid.painted(i), "tap to paint");
            grid.next();
        }
        check(grid.position() == 0, "forward wrap");

        grid.previous();
        check(grid.position() == PixelGrid.SIZE - 1, "backward wrap");
        grid.toggle();
        boolean[] saved = grid.snapshot();
        grid.toggle();
        check(!saved[grid.position()], "snapshot is isolated");

        PixelGrid restored = new PixelGrid(saved, grid.position());
        saved[0] = false;
        check(restored.position() == grid.position(), "cursor restored");
        check(!restored.painted(restored.position()), "erase persists");
        for (int i = PixelGrid.SIZE - 2; i >= 0; i--) {
            restored.previous();
            check(restored.position() == i && restored.painted(i), "other cells preserved");
        }

        PixelGrid invalid = new PixelGrid(new boolean[] {true}, -1);
        check(invalid.position() == 0 && !invalid.painted(0), "invalid state ignored");
        check(new PixelGrid(null, PixelGrid.SIZE).position() == 0, "upper bound");
        System.out.println("PixelGrid tests passed");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
