package br.com.xpinc.treasury.main.presentation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TreasuryMainViewModel$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ TreasuryMainViewModel IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = TreasuryMainViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
