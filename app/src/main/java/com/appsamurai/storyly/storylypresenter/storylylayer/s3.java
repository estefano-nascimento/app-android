package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class s3 extends View {
    public float a;
    public int b;
    public final Lazy c;
    public final Path d;
    public final Lazy e;

    public static final class a extends Lambda implements Function0<Float> {
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(s3.this.a * 4.0f);
        }

        public a() {
            super(0);
        }
    }

    public s3(Context context) {
        super(context);
        this.b = -16777216;
        this.c = LazyKt.lazy(new a());
        this.d = new Path();
        this.e = LazyKt.lazy(new b());
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        this.d.moveTo(0.0f, 0.0f);
        this.d.lineTo(0.0f, getMeasuredHeight());
        canvas.drawPath(this.d, (Paint) this.e.getValue());
    }

    public static final class b extends Lambda implements Function0<Paint> {
        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint();
            s3 s3Var = s3.this;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(s3Var.a);
            paint.setColor(s3Var.b);
            paint.setPathEffect(new DashPathEffect(new float[]{((Number) s3Var.c.getValue()).floatValue(), ((Number) s3Var.c.getValue()).floatValue() * 0.8f}, 0.0f));
            return paint;
        }

        public b() {
            super(0);
        }
    }
}
