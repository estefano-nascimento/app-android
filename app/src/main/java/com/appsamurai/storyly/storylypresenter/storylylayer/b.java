package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Drawable {
    public final float a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Lazy f = LazyKt.lazy(new C0198b());
    public final Lazy g = LazyKt.lazy(new a());
    public final Path h = new Path();

    public b(float f, int i, int i2, int i3, int i4) {
        this.a = f;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        float f = this.c / 2.0f;
        canvas.save();
        Path path = this.h;
        float f2 = f + 0.0f;
        path.moveTo(this.a + 0.0f + f, f2);
        float f3 = iWidth;
        path.lineTo((f3 - this.a) - f, f2);
        float f4 = this.a * 2.0f;
        float f5 = f3 - f;
        path.arcTo(new RectF((f3 - f4) - f, f2, f5, f4 + 0.0f), 270.0f, 90.0f);
        path.lineTo(f5, iHeight - this.b);
        float f6 = iHeight;
        float f7 = f6 - f;
        path.lineTo(f5, f7 - (this.b / 11));
        float f8 = this.b;
        path.arcTo(new RectF(f5 - (f8 / 2.0f), f6 - (f8 / 11.0f), f5, f7), 0.0f, 45.0f);
        path.lineTo(f5 - this.b, iHeight - r9);
        path.lineTo((this.a * 2.0f) + 0.0f + f, iHeight - this.b);
        float f9 = this.a;
        float f10 = f9 * 2.0f;
        path.arcTo(new RectF(f2, (f6 - f10) - this.b, f10 + 0.0f + f, iHeight - r9), 90.0f, 90.0f);
        path.lineTo(f2, this.a + 0.0f + f);
        float f11 = (this.a * 2.0f) + 0.0f + f;
        path.arcTo(new RectF(f2, f2, f11, f11), 180.0f, 90.0f);
        canvas.drawPath(this.h, (Paint) this.f.getValue());
        canvas.drawPath(this.h, (Paint) this.g.getValue());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public static final class a extends Lambda implements Function0<Paint> {
        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint(1);
            b bVar = b.this;
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(bVar.e);
            paint.setDither(true);
            return paint;
        }

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.b$b, reason: collision with other inner class name */
    public static final class C0198b extends Lambda implements Function0<Paint> {
        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint(1);
            b bVar = b.this;
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(bVar.d);
            paint.setStrokeWidth(bVar.c);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setDither(true);
            return paint;
        }

        public C0198b() {
            super(0);
        }
    }
}
