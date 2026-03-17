package br.com.xp.shared.legacy.extensions;

import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda1 implements Action {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.$r8$lambda$WT9cTTHabtio615vH0S6c82mY6U();
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
    }
}
