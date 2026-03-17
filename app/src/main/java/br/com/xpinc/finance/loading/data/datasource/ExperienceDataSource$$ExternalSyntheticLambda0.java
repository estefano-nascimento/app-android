package br.com.xpinc.finance.loading.data.datasource;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ExperienceDataSource$$ExternalSyntheticLambda0 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = ExperienceDataSource.IsEnabledMessageCompanion((Throwable) obj);
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return boolIsEnabledMessageCompanion;
    }
}
