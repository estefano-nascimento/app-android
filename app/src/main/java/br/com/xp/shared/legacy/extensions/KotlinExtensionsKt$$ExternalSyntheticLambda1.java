package br.com.xp.shared.legacy.extensions;

import android.animation.ValueAnimator;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class KotlinExtensionsKt$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ TextView IsEnabledMessageCompanion;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.$r8$lambda$wfrSGvZmzrMuhuN68QK1w9XeXCs(this.IsEnabledMessageCompanion, valueAnimator);
        if (i3 == 0) {
            throw null;
        }
    }
}
