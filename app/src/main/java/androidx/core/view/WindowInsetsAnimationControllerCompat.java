package androidx.core.view;

import android.view.WindowInsetsAnimationController;

/* JADX INFO: loaded from: classes6.dex */
public final class WindowInsetsAnimationControllerCompat {
    private final Impl ColorUtils;

    WindowInsetsAnimationControllerCompat(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.ColorUtils = new Impl30(windowInsetsAnimationController);
    }

    static class Impl {
        Impl() {
        }
    }

    static class Impl30 extends Impl {
        private final WindowInsetsAnimationController FlutterError;

        Impl30(WindowInsetsAnimationController windowInsetsAnimationController) {
            this.FlutterError = windowInsetsAnimationController;
        }
    }
}
