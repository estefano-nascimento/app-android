package br.com.xpinc.widgets.shared.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class MoneyExtensionKt$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            MoneyExtensionKt.IsEnabledMessageCompanion();
            obj2.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = MoneyExtensionKt.IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        obj2.hashCode();
        throw null;
    }
}
