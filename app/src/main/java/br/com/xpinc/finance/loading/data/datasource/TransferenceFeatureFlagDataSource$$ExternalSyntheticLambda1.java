package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class TransferenceFeatureFlagDataSource$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) TransferenceFeatureFlagDataSource.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessage, obj}, -2043754136, 2043754138, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }
}
