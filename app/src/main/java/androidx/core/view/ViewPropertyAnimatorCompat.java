package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewPropertyAnimatorCompat {
    private final WeakReference<View> IsEnabledMessage;

    ViewPropertyAnimatorCompat(View view) {
        this.IsEnabledMessage = new WeakReference<>(view);
    }

    public final ViewPropertyAnimatorCompat ColorUtils(long j) {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public final ViewPropertyAnimatorCompat ColorUtilsCompanion(float f) {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public final ViewPropertyAnimatorCompat IsEnabledMessage(float f) {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    public final long ColorUtils() {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public final ViewPropertyAnimatorCompat ColorUtilsCompanion(Interpolator interpolator) {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public final ViewPropertyAnimatorCompat ColorUtilsCompanion(long j) {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public final void ColorUtilsCompanion() {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void FlutterError() {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public final ViewPropertyAnimatorCompat IsEnabledMessageCompanion(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        View view = this.IsEnabledMessage.get();
        if (view != null) {
            ColorUtilsCompanion(view, viewPropertyAnimatorListener);
        }
        return this;
    }

    private void ColorUtilsCompanion(final View view, final ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (viewPropertyAnimatorListener != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.ViewPropertyAnimatorCompat.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    viewPropertyAnimatorListener.FlutterError(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorListener.ColorUtilsCompanion(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    viewPropertyAnimatorListener.ColorUtils(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    public final ViewPropertyAnimatorCompat IsEnabledMessage(final ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener) {
        final View view = this.IsEnabledMessage.get();
        if (view != null) {
            view.animate().setUpdateListener(viewPropertyAnimatorUpdateListener != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.ViewPropertyAnimatorCompat$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener2 = viewPropertyAnimatorUpdateListener;
                    View view2 = view;
                    viewPropertyAnimatorUpdateListener2.IsEnabledMessageCompanion();
                }
            } : null);
        }
        return this;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }
    }
}
