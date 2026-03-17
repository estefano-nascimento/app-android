package br.com.xp.shared.legacy.extensions;

import android.animation.ValueAnimator;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ViewExtensionsKt$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ ProgressBar ColorUtils;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewExtensionsKt.$r8$lambda$mkxYR_Vf5OyNiNjmes2xHnOz6Bo(this.ColorUtils, valueAnimator);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
