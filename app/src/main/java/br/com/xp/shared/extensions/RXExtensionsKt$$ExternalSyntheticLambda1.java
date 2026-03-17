package br.com.xp.shared.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RXExtensionsKt$$ExternalSyntheticLambda1 implements Consumer {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RXExtensionsKt.m412$r8$lambda$b9p470iud6NQh8fyruXsw3k5Z8(this.IsEnabledMessage, obj);
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
