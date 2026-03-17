package br.com.xp.shared.extensions;

import android.animation.ValueAnimator;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class KotlinExtensionsKt$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ TextView IsEnabledMessageCompanion;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.m409$r8$lambda$AXpb9UIoNaQqJrRBNKd0R2apSc(this.IsEnabledMessageCompanion, valueAnimator);
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
