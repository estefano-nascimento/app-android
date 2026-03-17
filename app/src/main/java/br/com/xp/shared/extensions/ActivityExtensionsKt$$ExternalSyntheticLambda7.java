package br.com.xp.shared.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda7 implements Consumer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.$r8$lambda$SOiAtXcTN0cUe9TYVDpKR6LI_ZI(this.ColorUtils, obj);
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
