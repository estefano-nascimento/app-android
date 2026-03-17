package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.RelativeLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends RelativeLayout {
    public int a;
    public float b;
    public int c;
    public float d;
    public float e;
    public final Path f;
    public final Lazy g;
    public final Lazy h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.a = -16777216;
        this.c = -16777216;
        this.f = new Path();
        this.g = LazyKt.lazy(new a());
        this.h = LazyKt.lazy(new b());
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = this.b / 2.0f;
        Path path = this.f;
        float f2 = f + 0.0f;
        path.moveTo(this.d + 0.0f + f, f2);
        path.lineTo((measuredWidth - this.d) - f, f2);
        float f3 = this.d * 2.0f;
        float f4 = measuredWidth - f;
        path.arcTo(new RectF((measuredWidth - f3) - f, f2, f4, f3 + 0.0f), 270.0f, 90.0f);
        float f5 = measuredHeight / 2.0f;
        path.lineTo(f4, f5 - this.e);
        float f6 = this.e;
        path.arcTo(new RectF((measuredWidth - f6) - f, f5 - f6, (measuredWidth + f6) - f, f6 + f5), 270.0f, -180.0f);
        path.lineTo(f4, (measuredHeight - this.d) - f);
        float f7 = measuredHeight - f;
        float f8 = this.d * 2.0f;
        path.arcTo(new RectF((measuredWidth - f8) - f, (measuredHeight - f8) - f, f4, f7), 0.0f, 90.0f);
        path.lineTo(this.d + 0.0f + f, f7);
        float f9 = this.d * 2.0f;
        path.arcTo(new RectF(f2, measuredHeight - f9, f9 + 0.0f + f, f7), 90.0f, 90.0f);
        path.lineTo(f2, this.e + f5);
        float f10 = this.e;
        path.arcTo(new RectF(((-1.0f) * f10) + f, f5 - f10, f10 + f, f5 + f10), 90.0f, -180.0f);
        path.lineTo(f2, this.d + 0.0f + f);
        float f11 = (this.d * 2.0f) + 0.0f + f;
        path.arcTo(new RectF(f2, f2, f11, f11), 180.0f, 90.0f);
        if (canvas != null) {
            canvas.drawPath(this.f, (Paint) this.h.getValue());
        }
        if (canvas != null) {
            canvas.drawPath(this.f, (Paint) this.g.getValue());
        }
    }

    public static final class a extends Lambda implements Function0<Paint> {
        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint(1);
            g gVar = g.this;
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(gVar.a);
            return paint;
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<Paint> {
        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint(1);
            g gVar = g.this;
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(gVar.c);
            paint.setStrokeWidth(gVar.b);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setDither(true);
            paint.setAntiAlias(true);
            return paint;
        }

        public b() {
            super(0);
        }
    }
}
