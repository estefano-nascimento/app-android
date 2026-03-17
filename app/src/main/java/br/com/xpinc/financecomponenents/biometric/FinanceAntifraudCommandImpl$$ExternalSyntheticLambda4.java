package br.com.xpinc.financecomponenents.biometric;

import br.com.xpinc.antifraud.CanEnrollMfaResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FinanceAntifraudCommandImpl$$ExternalSyntheticLambda4 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ FinanceAntifraudCommandImpl FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = FinanceAntifraudCommandImpl.ColorUtilsCompanion(this.FlutterError, (CanEnrollMfaResult) obj);
        int i4 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
