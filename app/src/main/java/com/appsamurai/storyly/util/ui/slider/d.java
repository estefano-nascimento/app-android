package com.appsamurai.storyly.util.ui.slider;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Drawable {
    public int a;
    public final TextPaint b;
    public Spannable c;
    public Layout.Alignment d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final float i;
    public float j;
    public StaticLayout k;

    public d(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = i;
        TextPaint textPaint = new TextPaint();
        this.b = textPaint;
        this.d = Layout.Alignment.ALIGN_CENTER;
        this.i = 1.0f;
        textPaint.density = context.getResources().getDisplayMetrics().density;
        textPaint.setAntiAlias(true);
        textPaint.setDither(true);
        textPaint.setFilterBitmap(true);
        textPaint.setColor(-1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        canvas.save();
        canvas.translate(this.e, this.f);
        int i = 0;
        if (!TextUtils.isEmpty(this.c)) {
            Spannable spannable = this.c;
            Intrinsics.checkNotNull(spannable);
            Spannable spannable2 = this.c;
            Intrinsics.checkNotNull(spannable2);
            ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = (ViewTreeObserver.OnPreDrawListener[]) spannable.getSpans(0, spannable2.length(), ViewTreeObserver.OnPreDrawListener.class);
            int length = onPreDrawListenerArr.length - 1;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    onPreDrawListenerArr[i2].onPreDraw();
                    if (i3 > length) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
        }
        canvas.translate(0.0f, 0.0f);
        StaticLayout staticLayout = null;
        if (this.d != Layout.Alignment.ALIGN_NORMAL) {
            StaticLayout staticLayout2 = this.k;
            if (staticLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                staticLayout2 = null;
            }
            if (staticLayout2 != null && staticLayout2.getLineCount() != 0) {
                int lineCount = staticLayout2.getLineCount();
                int iMin = Integer.MAX_VALUE;
                if (lineCount >= 0) {
                    while (true) {
                        iMin = Math.min(iMin, (int) staticLayout2.getLineLeft(i));
                        if (i == lineCount) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                i = iMin;
            }
            canvas.rotate(this.j * (-1.0f));
            canvas.save();
            canvas.translate(-i, 0.0f);
            StaticLayout staticLayout3 = this.k;
            if (staticLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                staticLayout = staticLayout3;
            }
            staticLayout.draw(canvas);
            canvas.restore();
        } else {
            StaticLayout staticLayout4 = this.k;
            if (staticLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                staticLayout = staticLayout4;
            }
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "");
        this.e = rect.left;
        this.f = rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        a();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        a();
        invalidateSelf();
    }

    public final void a() {
        int lineCount;
        Spannable spannable = this.c;
        if (spannable == null || spannable == null) {
            return;
        }
        int iMax = 0;
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannable.toString(), 0, spannable.length(), this.b, this.a).setAlignment(this.d).setLineSpacing(0.0f, this.i).setIncludePad(false).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "");
        this.k = staticLayoutBuild;
        StaticLayout staticLayout = null;
        if (staticLayoutBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            staticLayoutBuild = null;
        }
        if (staticLayoutBuild != null && (lineCount = staticLayoutBuild.getLineCount()) >= 0) {
            int i = 0;
            while (true) {
                iMax = Math.max(iMax, MathKt.roundToInt(staticLayoutBuild.getLineRight(i) - staticLayoutBuild.getLineLeft(i)));
                if (i == lineCount) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.g = iMax + Math.round(0.0f);
        StaticLayout staticLayout2 = this.k;
        if (staticLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            staticLayout = staticLayout2;
        }
        this.h = staticLayout.getHeight() + Math.round(0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.h;
    }
}
