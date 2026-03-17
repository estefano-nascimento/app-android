package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class SoftwareKeyboardControllerCompat {
    private final Impl FlutterError;

    public SoftwareKeyboardControllerCompat(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.FlutterError = new Impl30(view);
        } else {
            this.FlutterError = new Impl20(view);
        }
    }

    public final void FlutterError() {
        this.FlutterError.IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessage() {
        this.FlutterError.ColorUtils();
    }

    static class Impl {
        void ColorUtils() {
        }

        void IsEnabledMessageCompanion() {
        }

        Impl() {
        }
    }

    static class Impl20 extends Impl {
        private final View IsEnabledMessage;

        Impl20(View view) {
            this.IsEnabledMessage = view;
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void IsEnabledMessageCompanion() {
            final View viewFindViewById = this.IsEnabledMessage;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.IsEnabledMessage.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void ColorUtils() {
            View view = this.IsEnabledMessage;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.IsEnabledMessage.getWindowToken(), 0);
            }
        }
    }

    static class Impl30 extends Impl20 {
        private WindowInsetsController IsEnabledMessage;
        private View IsEnabledMessageCompanion;

        Impl30(View view) {
            super(view);
            this.IsEnabledMessageCompanion = view;
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void IsEnabledMessageCompanion() {
            if (this.IsEnabledMessageCompanion != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) this.IsEnabledMessageCompanion.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.IsEnabledMessage;
            if (windowInsetsController == null) {
                View view = this.IsEnabledMessageCompanion;
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.IsEnabledMessageCompanion();
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void ColorUtils() {
            View view;
            WindowInsetsController windowInsetsController = this.IsEnabledMessage;
            if (windowInsetsController == null) {
                View view2 = this.IsEnabledMessageCompanion;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda5
                    @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i) {
                        atomicBoolean.set((i & 8) != 0);
                    }
                };
                windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
                if (!atomicBoolean.get() && (view = this.IsEnabledMessageCompanion) != null) {
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.IsEnabledMessageCompanion.getWindowToken(), 0);
                }
                windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
                windowInsetsController.hide(WindowInsets.Type.ime());
                return;
            }
            super.ColorUtils();
        }
    }
}
