package br.com.xpinc.finance.loading.data.datasource;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda2 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        Throwable th = (Throwable) obj;
        if (i2 % 2 == 0) {
            TransferenceFeatureFlagDataSource.IsEnabledMessageCompanion(th);
            throw null;
        }
        Boolean boolIsEnabledMessageCompanion = TransferenceFeatureFlagDataSource.IsEnabledMessageCompanion(th);
        int i3 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessageCompanion;
    }
}
