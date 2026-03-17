package br.com.xpinc.finance.loading.data.datasource;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda4 implements Function {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            TransferenceFeatureFlagDataSource.FlutterError(this.ColorUtilsCompanion, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Boolean boolFlutterError = TransferenceFeatureFlagDataSource.FlutterError(this.ColorUtilsCompanion, obj);
        int i3 = FlutterError + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolFlutterError;
    }
}
