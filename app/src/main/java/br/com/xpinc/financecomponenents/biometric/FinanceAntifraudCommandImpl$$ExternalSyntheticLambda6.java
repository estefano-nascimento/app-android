package br.com.xpinc.financecomponenents.biometric;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FinanceAntifraudCommandImpl$$ExternalSyntheticLambda6 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ FinanceAntifraudCommandImpl ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = FinanceAntifraudCommandImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
