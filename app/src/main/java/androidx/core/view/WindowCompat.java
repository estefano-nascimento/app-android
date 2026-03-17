package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public final class WindowCompat {
    private WindowCompat() {
    }

    public static void IsEnabledMessageCompanion(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.FlutterError(window, z);
        } else {
            Api16Impl.ColorUtils(window, z);
        }
    }

    static class Api16Impl {
        private Api16Impl() {
        }

        static void ColorUtils(Window window, boolean z) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static void FlutterError(Window window, boolean z) {
            window.setDecorFitsSystemWindows(z);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api28Impl {
        private Api28Impl() {
        }
    }
}
