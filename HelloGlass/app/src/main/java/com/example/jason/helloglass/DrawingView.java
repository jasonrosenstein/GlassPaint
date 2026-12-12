package com.example.jason.helloglass;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

final class DrawingView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final PixelGrid grid;
    private final String hint;

    DrawingView(Context context, PixelGrid grid) {
        super(context);
        this.grid = grid;
        hint = context.getString(R.string.drawing_hint);
        setBackgroundColor(Color.BLACK);
        paint.setTextAlign(Paint.Align.CENTER);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float step = Math.min(width * 0.9f, height * 0.76f) / PixelGrid.SIDE;
        float left = (width - PixelGrid.SIDE * step) / 2;
        float top = height * 0.05f;
        float gap = step * 0.08f;
        for (int i = 0; i < PixelGrid.SIZE; i++) {
            float x = left + (i % PixelGrid.SIDE) * step;
            float y = top + (i / PixelGrid.SIDE) * step;
            if (i == grid.position()) {
                paint.setColor(Color.WHITE);
                canvas.drawRect(x, y, x + step, y + step, paint);
            }
            paint.setColor(grid.painted(i) ? Color.CYAN : Color.DKGRAY);
            canvas.drawRect(x + gap, y + gap, x + step - gap, y + step - gap, paint);
        }
        paint.setColor(Color.WHITE);
        paint.setTextSize(height * 0.08f);
        float textWidth = paint.measureText(hint);
        if (textWidth > width * 0.9f) {
            paint.setTextSize(paint.getTextSize() * width * 0.9f / textWidth);
        }
        canvas.drawText(hint, width / 2, height * 0.94f, paint);
    }
}
