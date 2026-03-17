package br.com.xp.shared.legacy.extensions;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class KotlinExtensionsKt$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ View IsEnabledMessageCompanion;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        KotlinExtensionsKt.$r8$lambda$mDk9xjIlqV7SVMPcSYuxp6YlXBU(this.IsEnabledMessageCompanion, valueAnimator);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
    }
}
