package br.com.xp.shared.legacy.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RXExtensionsKt$$ExternalSyntheticLambda1 implements Consumer {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RXExtensionsKt.$r8$lambda$EVpGuYvQwLBz9biSPMY51mr6_9w(this.IsEnabledMessageCompanion, obj);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
    }
}
