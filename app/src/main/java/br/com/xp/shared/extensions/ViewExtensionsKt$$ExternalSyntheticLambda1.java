package br.com.xp.shared.extensions;

import android.animation.ValueAnimator;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ViewExtensionsKt$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ ProgressBar ColorUtilsCompanion;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewExtensionsKt.$r8$lambda$E63mV8k318Uu1htLrfMSbbgB2O4(this.ColorUtilsCompanion, valueAnimator);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
