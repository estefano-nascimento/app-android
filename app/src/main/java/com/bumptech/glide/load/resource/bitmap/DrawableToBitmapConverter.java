package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes4.dex */
final class DrawableToBitmapConverter {
    private static final BitmapPool IsEnabledMessageCompanion = new BitmapPoolAdapter() { // from class: com.bumptech.glide.load.resource.bitmap.DrawableToBitmapConverter.1
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter, com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
        public final void FlutterError(Bitmap bitmap) {
        }
    };

    private DrawableToBitmapConverter() {
    }

    static Resource<Bitmap> IsEnabledMessage(BitmapPool bitmapPool, Drawable drawable, int i, int i2) {
        Bitmap bitmapIsEnabledMessageCompanion;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmapIsEnabledMessageCompanion = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapIsEnabledMessageCompanion = null;
        } else {
            bitmapIsEnabledMessageCompanion = IsEnabledMessageCompanion(bitmapPool, current, i, i2);
            z = true;
        }
        if (!z) {
            bitmapPool = IsEnabledMessageCompanion;
        }
        return BitmapResource.IsEnabledMessage(bitmapIsEnabledMessageCompanion, bitmapPool);
    }

    private static Bitmap IsEnabledMessageCompanion(BitmapPool bitmapPool, Drawable drawable, int i, int i2) {
        if (i == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            return null;
        }
        if (i2 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        Lock lockColorUtils = TransformationUtils.ColorUtils();
        lockColorUtils.lock();
        Bitmap bitmapIsEnabledMessage = bitmapPool.IsEnabledMessage(i, i2, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapIsEnabledMessage);
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapIsEnabledMessage;
        } finally {
            lockColorUtils.unlock();
        }
    }
}
