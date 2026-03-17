package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.transference.service.model.TEDAllowListResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        Object obj2 = null;
        TEDAllowListResponse tEDAllowListResponse = (TEDAllowListResponse) obj;
        if (i2 % 2 != 0) {
            TransferenceFeatureFlagDataSource.ColorUtilsCompanion(tEDAllowListResponse);
            throw null;
        }
        Boolean boolColorUtilsCompanion = TransferenceFeatureFlagDataSource.ColorUtilsCompanion(tEDAllowListResponse);
        int i3 = FlutterError + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return boolColorUtilsCompanion;
        }
        obj2.hashCode();
        throw null;
    }
}
