package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.collection.SimpleArrayMap;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes2.dex */
public final class WindowInsetsControllerCompat {
    private final Impl FlutterError;

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnControllableInsetsChangedListener {
        void FlutterError(WindowInsetsControllerCompat windowInsetsControllerCompat, int i);
    }

    public WindowInsetsControllerCompat(Window window, View view) {
        SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat = new SoftwareKeyboardControllerCompat(view);
        if (Build.VERSION.SDK_INT >= 30) {
            this.FlutterError = new Impl30(window, this, softwareKeyboardControllerCompat);
        } else if (Build.VERSION.SDK_INT >= 26) {
            this.FlutterError = new Impl26(window, softwareKeyboardControllerCompat);
        } else {
            this.FlutterError = new Impl23(window, softwareKeyboardControllerCompat);
        }
    }

    public final void ColorUtils(boolean z) {
        this.FlutterError.IsEnabledMessage(z);
    }

    public final void FlutterError(boolean z) {
        this.FlutterError.ColorUtilsCompanion(z);
    }

    static class Impl {
        public void ColorUtilsCompanion(boolean z) {
        }

        public void IsEnabledMessage(boolean z) {
        }

        Impl() {
        }
    }

    static class Impl20 extends Impl {
        private final SoftwareKeyboardControllerCompat ColorUtils;
        protected final Window IsEnabledMessageCompanion;

        Impl20(Window window, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            this.IsEnabledMessageCompanion = window;
            this.ColorUtils = softwareKeyboardControllerCompat;
        }

        protected void IsEnabledMessage(int i) {
            View decorView = this.IsEnabledMessageCompanion.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        protected void ColorUtilsCompanion(int i) {
            View decorView = this.IsEnabledMessageCompanion.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        protected void ColorUtils(int i) {
            this.IsEnabledMessageCompanion.addFlags(i);
        }

        protected void IsEnabledMessageCompanion(int i) {
            this.IsEnabledMessageCompanion.clearFlags(i);
        }
    }

    static class Impl23 extends Impl20 {
        Impl23(Window window, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            super(window, softwareKeyboardControllerCompat);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void IsEnabledMessage(boolean z) {
            if (z) {
                IsEnabledMessageCompanion(67108864);
                ColorUtils(Integer.MIN_VALUE);
                IsEnabledMessage(8192);
                return;
            }
            ColorUtilsCompanion(8192);
        }
    }

    static class Impl26 extends Impl23 {
        Impl26(Window window, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            super(window, softwareKeyboardControllerCompat);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void ColorUtilsCompanion(boolean z) {
            if (z) {
                IsEnabledMessageCompanion(C.BUFFER_FLAG_FIRST_SAMPLE);
                ColorUtils(Integer.MIN_VALUE);
                IsEnabledMessage(16);
                return;
            }
            ColorUtilsCompanion(16);
        }
    }

    static class Impl30 extends Impl {
        private final SimpleArrayMap<OnControllableInsetsChangedListener, WindowInsetsController.OnControllableInsetsChangedListener> ColorUtils;
        final SoftwareKeyboardControllerCompat ColorUtilsCompanion;
        final WindowInsetsControllerCompat FlutterError;
        final WindowInsetsController IsEnabledMessage;
        protected Window IsEnabledMessageCompanion;

        Impl30(Window window, WindowInsetsControllerCompat windowInsetsControllerCompat, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            this(window.getInsetsController(), windowInsetsControllerCompat, softwareKeyboardControllerCompat);
            this.IsEnabledMessageCompanion = window;
        }

        Impl30(WindowInsetsController windowInsetsController, WindowInsetsControllerCompat windowInsetsControllerCompat, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            this.ColorUtils = new SimpleArrayMap<>();
            this.IsEnabledMessage = windowInsetsController;
            this.FlutterError = windowInsetsControllerCompat;
            this.ColorUtilsCompanion = softwareKeyboardControllerCompat;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void IsEnabledMessage(boolean z) {
            if (z) {
                if (this.IsEnabledMessageCompanion != null) {
                    ColorUtilsCompanion(8192);
                }
                this.IsEnabledMessage.setSystemBarsAppearance(8, 8);
            } else {
                if (this.IsEnabledMessageCompanion != null) {
                    ColorUtils(8192);
                }
                this.IsEnabledMessage.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void ColorUtilsCompanion(boolean z) {
            if (z) {
                if (this.IsEnabledMessageCompanion != null) {
                    ColorUtilsCompanion(16);
                }
                this.IsEnabledMessage.setSystemBarsAppearance(16, 16);
            } else {
                if (this.IsEnabledMessageCompanion != null) {
                    ColorUtils(16);
                }
                this.IsEnabledMessage.setSystemBarsAppearance(0, 16);
            }
        }

        /* JADX INFO: renamed from: androidx.core.view.WindowInsetsControllerCompat$Impl30$1, reason: invalid class name */
        class AnonymousClass1 implements WindowInsetsAnimationControlListener {
            private WindowInsetsAnimationControllerCompat IsEnabledMessage;
            final /* synthetic */ WindowInsetsAnimationControlListenerCompat IsEnabledMessageCompanion;

            public void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
                WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat = new WindowInsetsAnimationControllerCompat(windowInsetsAnimationController);
                this.IsEnabledMessage = windowInsetsAnimationControllerCompat;
                this.IsEnabledMessageCompanion.IsEnabledMessage(windowInsetsAnimationControllerCompat, i);
            }

            public void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.IsEnabledMessageCompanion.FlutterError(this.IsEnabledMessage);
            }

            public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(windowInsetsAnimationController == null ? null : this.IsEnabledMessage);
            }
        }

        /* synthetic */ void kr_(OnControllableInsetsChangedListener onControllableInsetsChangedListener, WindowInsetsController windowInsetsController, int i) {
            if (this.IsEnabledMessage == windowInsetsController) {
                onControllableInsetsChangedListener.FlutterError(this.FlutterError, i);
            }
        }

        protected void ColorUtils(int i) {
            View decorView = this.IsEnabledMessageCompanion.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        protected void ColorUtilsCompanion(int i) {
            View decorView = this.IsEnabledMessageCompanion.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }
    }
}
