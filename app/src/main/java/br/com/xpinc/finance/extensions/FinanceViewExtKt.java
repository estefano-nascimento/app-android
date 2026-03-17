package br.com.xpinc.finance.extensions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import br.com.xpinc.finance.extensions.Slide;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroid/view/View;", "Lbr/com/xpinc/finance/extensions/Slide;", "p0", "", "IsEnabledMessage", "(Landroid/view/View;Lbr/com/xpinc/finance/extensions/Slide;)V", "Landroid/view/inputmethod/InputMethodManager;", "p1", "ColorUtils", "(Landroid/view/View;Landroid/view/inputmethod/InputMethodManager;)V", "", "ColorUtilsCompanion", "(Landroid/view/View;Z)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceViewExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final void IsEnabledMessage(final View view, Slide slide) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(slide, "");
            boolean z = slide instanceof Slide.Up;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(slide, "");
        if (slide instanceof Slide.Up) {
            if (view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(0);
            view.setAlpha(1.0f);
            view.setTranslationY(0.0f);
            view.animate().translationY(-view.getHeight()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: br.com.xpinc.finance.extensions.FinanceViewExtKt$slide$1
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 27;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    view.setVisibility(8);
                    view.setAlpha(0.0f);
                    int i6 = IsEnabledMessage + 69;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
            return;
        }
        if (!(slide instanceof Slide.Down)) {
            throw new NoWhenBranchMatchedException();
        }
        view.setVisibility(0);
        view.setAlpha(0.0f);
        view.setTranslationY(-view.getHeight());
        view.animate().translationY(0.0f).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: br.com.xpinc.finance.extensions.FinanceViewExtKt$slide$2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                view.setVisibility(0);
                view.setAlpha(1.0f);
                int i6 = IsEnabledMessageCompanion + 51;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 18 / 0;
                }
            }
        });
        int i3 = FlutterError + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static final void ColorUtils(View view, InputMethodManager inputMethodManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputMethodManager, "");
        if (view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final void ColorUtilsCompanion(View view, boolean z) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        if (!z) {
            int i3 = ColorUtilsCompanion + 79;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i = 8;
        } else {
            int i5 = ColorUtilsCompanion + 61;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        view.setVisibility(i);
    }
}
