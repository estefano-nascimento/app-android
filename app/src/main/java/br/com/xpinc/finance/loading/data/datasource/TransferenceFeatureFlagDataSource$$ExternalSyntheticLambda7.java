package br.com.xpinc.finance.loading.data.datasource;

import io.reactivex.functions.BiFunction;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda7 implements BiFunction {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function2 FlutterError;

    @Override // io.reactivex.functions.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = TransferenceFeatureFlagDataSource.IsEnabledMessageCompanion(this.FlutterError, obj, obj2);
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
