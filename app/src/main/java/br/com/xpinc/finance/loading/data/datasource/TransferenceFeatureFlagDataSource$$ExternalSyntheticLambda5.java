package br.com.xpinc.finance.loading.data.datasource;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda5 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        Throwable th = (Throwable) obj;
        if (i2 % 2 != 0) {
            TransferenceFeatureFlagDataSource.ColorUtilsCompanion(th);
            throw null;
        }
        Boolean boolColorUtilsCompanion = TransferenceFeatureFlagDataSource.ColorUtilsCompanion(th);
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return boolColorUtilsCompanion;
    }
}
