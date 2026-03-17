package com.appsamurai.storyly.util.animation.models;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public interface b {

    public static final class a implements b {
        public static final a a = new a();
        public static final RectF b = new RectF();

        @Override // com.appsamurai.storyly.util.animation.models.b
        public final void a(Canvas canvas, Paint paint, float f) {
            Intrinsics.checkNotNullParameter(canvas, "");
            Intrinsics.checkNotNullParameter(paint, "");
            RectF rectF = b;
            rectF.set(0.0f, 0.0f, f, f);
            canvas.drawOval(rectF, paint);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.util.animation.models.b$b, reason: collision with other inner class name */
    public static final class C0204b implements b {
        public static final C0204b a = new C0204b();

        @Override // com.appsamurai.storyly.util.animation.models.b
        public final void a(Canvas canvas, Paint paint, float f) {
            Intrinsics.checkNotNullParameter(canvas, "");
            Intrinsics.checkNotNullParameter(paint, "");
            canvas.drawRect(0.0f, 0.0f, f, f, paint);
        }
    }

    void a(Canvas canvas, Paint paint, float f);
}
