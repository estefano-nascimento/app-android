package com.xpinc.soma.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/content/Context;", "", "p0", "p1", "p2", "", "p3", "p4", "p5", "Landroid/graphics/Bitmap;", "FlutterError", "(Landroid/content/Context;IIIFFF)Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class HachuraBitmapExtKt {
    public static final Bitmap FlutterError(Context context, int i, final int i2, int i3, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(context, "");
        if (i2 <= 0 || i <= 0) {
            return null;
        }
        final Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(i3);
        paint.setStrokeWidth(f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        final Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f4 = i2;
        int i4 = i + i2;
        Function2 function2 = new Function2() { // from class: com.xpinc.soma.utils.HachuraBitmapExtKt$$ExternalSyntheticLambda0
            public final /* synthetic */ float IsEnabledMessage = 0.0f;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HachuraBitmapExtKt.FlutterError(canvas, this.IsEnabledMessage, i2, paint, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        };
        Intrinsics.checkNotNullParameter(function2, "");
        float f5 = f + f2;
        do {
            function2.invoke(Float.valueOf(f5), Float.valueOf(f4 - f5));
            f5 += f * f2;
        } while (f5 <= i4);
        return BitmapExtKt.IsEnabledMessage(bitmapCreateBitmap, f3);
    }

    public static /* synthetic */ Unit FlutterError(Canvas canvas, float f, int i, Paint paint, float f2, float f3) {
        Intrinsics.checkNotNullParameter(canvas, "");
        Intrinsics.checkNotNullParameter(paint, "");
        canvas.drawLine(f, f3, f2, i, paint);
        return Unit.INSTANCE;
    }
}
