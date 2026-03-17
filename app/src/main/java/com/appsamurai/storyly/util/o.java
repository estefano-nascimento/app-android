package com.appsamurai.storyly.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public static final Lazy a = LazyKt.lazy(a.a);
    public static Rect b;

    public static final DisplayMetrics a() {
        Object value = a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (DisplayMetrics) value;
    }

    public static final Rect b() {
        Rect rect = b;
        if (rect != null) {
            return rect;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public static final Rect c() {
        return ((float) b().height()) / ((float) b().width()) >= 1.7777778f ? new Rect(0, 0, b().width(), (int) (b().width() * 1.7777778f)) : new Rect(0, 0, (int) (b().height() / 1.7777778f), b().height());
    }

    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        if (Build.VERSION.SDK_INT >= 35) {
            Object systemService = context.getSystemService("window");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
            WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
            Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "");
            WindowInsets windowInsets = currentWindowMetrics.getWindowInsets();
            Intrinsics.checkNotNullExpressionValue(windowInsets, "");
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "");
            Insets insetsIgnoringVisibility2 = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility2, "");
            DisplayMetrics displayMetricsA = a();
            Rect rect = new Rect(0, 0, displayMetricsA.widthPixels, (displayMetricsA.heightPixels - insetsIgnoringVisibility2.top) - insetsIgnoringVisibility.bottom);
            Intrinsics.checkNotNullParameter(rect, "");
            b = rect;
            return;
        }
        DisplayMetrics displayMetricsA2 = a();
        Rect rect2 = new Rect(0, 0, displayMetricsA2.widthPixels, displayMetricsA2.heightPixels);
        Intrinsics.checkNotNullParameter(rect2, "");
        b = rect2;
    }

    public static final float a(int i) {
        return i * (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static final int a(Number number) {
        Intrinsics.checkNotNullParameter(number, "");
        return MathKt.roundToInt(number.floatValue() * a().density);
    }

    public static final class a extends Lambda implements Function0<DisplayMetrics> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final DisplayMetrics invoke() {
            return Resources.getSystem().getDisplayMetrics();
        }

        public a() {
            super(0);
        }
    }
}
