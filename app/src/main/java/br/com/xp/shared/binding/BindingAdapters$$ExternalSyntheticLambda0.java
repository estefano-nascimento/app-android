package br.com.xp.shared.binding;

import android.animation.ValueAnimator;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class BindingAdapters$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ ProgressBar ColorUtils;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BindingAdapters.$r8$lambda$JnWnI7ugEPm_JcTxA_cySFrdkuU(this.ColorUtils, valueAnimator);
        int i4 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }
}
