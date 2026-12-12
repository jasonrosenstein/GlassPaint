package com.example.jason.helloglass;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;

import com.google.android.glass.touchpad.Gesture;
import com.google.android.glass.touchpad.GestureDetector;

public class MainActivity extends Activity implements GestureDetector.BaseListener {
    private static final String CELLS = "drawing.cells";
    private static final String CURSOR = "drawing.cursor";

    private PixelGrid grid;
    private DrawingView drawing;
    private GestureDetector gestures;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        grid = new PixelGrid(state == null ? null : state.getBooleanArray(CELLS),
                state == null ? 0 : state.getInt(CURSOR));
        drawing = new DrawingView(this, grid);
        setContentView(drawing);
        gestures = new GestureDetector(this);
        gestures.setBaseListener(this);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putBooleanArray(CELLS, grid.snapshot());
        state.putInt(CURSOR, grid.position());
        super.onSaveInstanceState(state);
    }

    @Override
    public boolean onGenericMotionEvent(MotionEvent event) {
        return gestures.onMotionEvent(event) || super.onGenericMotionEvent(event);
    }

    @Override
    public boolean onGesture(Gesture gesture) {
        if (gesture == Gesture.SWIPE_RIGHT) {
            grid.next();
        } else if (gesture == Gesture.SWIPE_LEFT) {
            grid.previous();
        } else if (gesture == Gesture.TAP) {
            grid.toggle();
        } else {
            // Leave swipe-down navigation to Glass.
            return false;
        }
        drawing.invalidate();
        return true;
    }
}
