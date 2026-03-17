package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class OneShotPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final Runnable ColorUtils;
    private ViewTreeObserver ColorUtilsCompanion;
    private final View IsEnabledMessage;

    private OneShotPreDrawListener(View view, Runnable runnable) {
        this.IsEnabledMessage = view;
        this.ColorUtilsCompanion = view.getViewTreeObserver();
        this.ColorUtils = runnable;
    }

    public static OneShotPreDrawListener ColorUtils(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        OneShotPreDrawListener oneShotPreDrawListener = new OneShotPreDrawListener(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener);
        view.addOnAttachStateChangeListener(oneShotPreDrawListener);
        return oneShotPreDrawListener;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        IsEnabledMessageCompanion();
        this.ColorUtils.run();
        return true;
    }

    private void IsEnabledMessageCompanion() {
        if (this.ColorUtilsCompanion.isAlive()) {
            this.ColorUtilsCompanion.removeOnPreDrawListener(this);
        } else {
            this.IsEnabledMessage.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.IsEnabledMessage.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.ColorUtilsCompanion = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        IsEnabledMessageCompanion();
    }
}
