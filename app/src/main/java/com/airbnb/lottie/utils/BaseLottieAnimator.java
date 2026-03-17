package com.airbnb.lottie.utils;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseLottieAnimator extends ValueAnimator {
    private final Set<ValueAnimator.AnimatorUpdateListener> ColorUtils = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorListener> IsEnabledMessage = new CopyOnWriteArraySet();

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ColorUtils.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ColorUtils.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.ColorUtils.clear();
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.IsEnabledMessage.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.IsEnabledMessage.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.IsEnabledMessage.clear();
    }

    final void ColorUtils(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.IsEnabledMessage) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(this, z);
            } else {
                animatorListener.onAnimationStart(this);
            }
        }
    }

    final void FlutterError() {
        Iterator<Animator.AnimatorListener> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    final void IsEnabledMessageCompanion(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.IsEnabledMessage) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationEnd(this, z);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    final void ColorUtils() {
        Iterator<Animator.AnimatorListener> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    final void IsEnabledMessageCompanion() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }
}
