package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes5.dex */
final class PicassoDrawable extends BitmapDrawable {
    private static final Paint ColorUtils = new Paint();
    long ColorUtilsCompanion;
    Drawable FlutterError;
    boolean IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private final float Messages_gKt;
    private final Picasso.LoadedFrom ToggleMessage;
    private final boolean WakelockPlusApiCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    static void IsEnabledMessage(ImageView imageView, Context context, Bitmap bitmap, Picasso.LoadedFrom loadedFrom, boolean z, boolean z2) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        imageView.setImageDrawable(new PicassoDrawable(context, bitmap, drawable, loadedFrom, z, z2));
    }

    static void IsEnabledMessageCompanion(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof Animatable) {
            ((Animatable) imageView.getDrawable()).start();
        }
    }

    private PicassoDrawable(Context context, Bitmap bitmap, Drawable drawable, Picasso.LoadedFrom loadedFrom, boolean z, boolean z2) {
        super(context.getResources(), bitmap);
        this.IsEnabledMessageCompanion = 255;
        this.WakelockPlusApiCompanion = z2;
        this.Messages_gKt = context.getResources().getDisplayMetrics().density;
        this.ToggleMessage = loadedFrom;
        if (loadedFrom == Picasso.LoadedFrom.MEMORY || z) {
            return;
        }
        this.FlutterError = drawable;
        this.IsEnabledMessage = true;
        this.ColorUtilsCompanion = SystemClock.uptimeMillis();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!this.IsEnabledMessage) {
            super.draw(canvas);
        } else {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.ColorUtilsCompanion) / 200.0f;
            if (fUptimeMillis >= 1.0f) {
                this.IsEnabledMessage = false;
                this.FlutterError = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.FlutterError;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (this.IsEnabledMessageCompanion * fUptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.IsEnabledMessageCompanion);
            }
        }
        if (this.WakelockPlusApiCompanion) {
            Paint paint = ColorUtils;
            paint.setColor(-1);
            canvas.drawPath(IsEnabledMessage((int) (this.Messages_gKt * 16.0f)), paint);
            paint.setColor(this.ToggleMessage.IsEnabledMessage);
            canvas.drawPath(IsEnabledMessage((int) (this.Messages_gKt * 15.0f)), paint);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.IsEnabledMessageCompanion = i;
        Drawable drawable = this.FlutterError;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        super.setAlpha(i);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.FlutterError;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        Drawable drawable = this.FlutterError;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    private static Path IsEnabledMessage(int i) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        float f = i;
        path.lineTo(f, 0.0f);
        path.lineTo(0.0f, f);
        return path;
    }
}
