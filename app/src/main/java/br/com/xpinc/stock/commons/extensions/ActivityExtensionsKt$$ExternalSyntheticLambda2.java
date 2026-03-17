package br.com.xpinc.stock.commons.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = ActivityExtensionsKt.IsEnabledMessage();
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
