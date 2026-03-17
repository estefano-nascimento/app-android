package com.appsamurai.storyly.util.ui.slider;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Drawable implements Drawable.Callback {
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final RectF c = new RectF();
    public float d = 0.9f;
    public int e;
    public int f;
    public float g;
    public float h;
    public float i;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        this.c.set(0.0f, (getBounds().height() / 2.0f) - (this.i / 2.0f), getBounds().width(), (getBounds().height() / 2.0f) + (this.i / 2.0f));
        RectF rectF = this.c;
        float f = this.g;
        canvas.drawRoundRect(rectF, f, f, this.a);
        this.c.set(0.0f, (getBounds().height() / 2.0f) - (this.i / 2.0f), this.d * getBounds().width(), (getBounds().height() / 2.0f) + (this.i / 2.0f));
        RectF rectF2 = this.c;
        float f2 = this.g;
        canvas.drawRoundRect(rectF2, f2, f2, this.b);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "");
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "");
        a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        this.a.setColorFilter(colorFilter);
    }

    public final void b(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "");
        a(bounds);
    }

    public final void a(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "");
        a(bounds);
    }

    public final void b(float f) {
        this.g = f / 2.0f;
        this.i = f;
        invalidateSelf();
    }

    public final void a(Rect rect) {
        this.b.setShader(new LinearGradient(0.0f, rect.exactCenterY(), rect.width(), rect.exactCenterY(), this.e, this.f, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Intrinsics.checkNotNullParameter(drawable, "");
        Intrinsics.checkNotNullParameter(runnable, "");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(drawable, "");
        Intrinsics.checkNotNullParameter(runnable, "");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.h;
    }

    public final void a(float f) {
        this.h = f;
    }

    public final Paint a() {
        return this.a;
    }
}
