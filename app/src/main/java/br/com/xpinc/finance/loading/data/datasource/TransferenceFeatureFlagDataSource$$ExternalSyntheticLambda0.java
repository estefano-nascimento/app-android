package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.transference.service.model.TEDAllowListResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = TransferenceFeatureFlagDataSource.IsEnabledMessageCompanion((TEDAllowListResponse) obj);
        int i4 = ColorUtils + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return boolIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
