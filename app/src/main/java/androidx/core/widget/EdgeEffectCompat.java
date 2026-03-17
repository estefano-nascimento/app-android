package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes2.dex */
public final class EdgeEffectCompat {
    private final EdgeEffect FlutterError;

    @Deprecated
    public EdgeEffectCompat(Context context) {
        this.FlutterError = new EdgeEffect(context);
    }

    public static EdgeEffect FlutterError(Context context, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.ColorUtilsCompanion(context, attributeSet);
        }
        return new EdgeEffect(context);
    }

    public static float IsEnabledMessage(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.ColorUtils(edgeEffect);
        }
        return 0.0f;
    }

    @Deprecated
    public final void IsEnabledMessage(int i, int i2) {
        this.FlutterError.setSize(i, i2);
    }

    @Deprecated
    public final boolean ColorUtils() {
        return this.FlutterError.isFinished();
    }

    @Deprecated
    public final void ColorUtilsCompanion() {
        this.FlutterError.finish();
    }

    @Deprecated
    public final boolean ColorUtils(float f) {
        this.FlutterError.onPull(f);
        return true;
    }

    public static void IsEnabledMessage(EdgeEffect edgeEffect, float f, float f2) {
        Api21Impl.IsEnabledMessageCompanion(edgeEffect, f, f2);
    }

    public static float FlutterError(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.ColorUtils(edgeEffect, f, f2);
        }
        IsEnabledMessage(edgeEffect, f, f2);
        return f;
    }

    @Deprecated
    public final boolean IsEnabledMessageCompanion() {
        this.FlutterError.onRelease();
        return this.FlutterError.isFinished();
    }

    @Deprecated
    public final boolean IsEnabledMessage(Canvas canvas) {
        return this.FlutterError.draw(canvas);
    }

    static class Api31Impl {
        private Api31Impl() {
        }

        public static EdgeEffect ColorUtilsCompanion(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        public static float ColorUtils(EdgeEffect edgeEffect, float f, float f2) {
            try {
                return edgeEffect.onPullDistance(f, f2);
            } catch (Throwable unused) {
                edgeEffect.onPull(f, f2);
                return 0.0f;
            }
        }

        public static float ColorUtils(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static void IsEnabledMessageCompanion(EdgeEffect edgeEffect, float f, float f2) {
            edgeEffect.onPull(f, f2);
        }
    }
}
