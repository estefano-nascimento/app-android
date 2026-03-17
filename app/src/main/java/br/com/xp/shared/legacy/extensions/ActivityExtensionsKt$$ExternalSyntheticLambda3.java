package br.com.xp.shared.legacy.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda3 implements Consumer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.$r8$lambda$qB5iDVHrhqZgMmFNEXQRy4RBi0o(this.ColorUtils, obj);
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
