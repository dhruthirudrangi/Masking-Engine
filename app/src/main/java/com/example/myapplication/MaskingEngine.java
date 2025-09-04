package com.example.myapplication;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.List;


public class MaskingEngine {

    public static Bitmap maskSensitiveAreasWithBlackout(Bitmap bitmap, List<BoundingBox> regions) {
        // Make bitmap mutable
        Bitmap mutableBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);

        Canvas canvas = new Canvas(mutableBitmap);
        Paint paint = new Paint();
        paint.setColor(Color.BLACK);
        paint.setStyle(Paint.Style.FILL);

        for (BoundingBox box : regions) {
            RectF rect = new RectF(
                    box.x,
                    box.y,
                    box.x + box.width,
                    box.y + box.height
            );
            canvas.drawRect(rect, paint);
        }

        return mutableBitmap;
    }
}
