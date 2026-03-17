package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public final class PathInterpolatorCompat {
    private PathInterpolatorCompat() {
    }

    public static Interpolator IsEnabledMessage(Path path) {
        return Api21Impl.ColorUtils(path);
    }

    public static Interpolator FlutterError(float f, float f2, float f3, float f4) {
        return Api21Impl.ColorUtils(f, f2, f3, f4);
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static Interpolator ColorUtils(Path path) {
            return new PathInterpolator(path);
        }

        static Interpolator ColorUtils(float f, float f2, float f3, float f4) {
            return new PathInterpolator(f, f2, f3, f4);
        }
    }
}
