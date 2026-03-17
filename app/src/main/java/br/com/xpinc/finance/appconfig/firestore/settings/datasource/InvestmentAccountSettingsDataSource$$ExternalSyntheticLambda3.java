package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class InvestmentAccountSettingsDataSource$$ExternalSyntheticLambda3 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 != 0) {
            return InvestmentAccountSettingsDataSource.ColorUtils(function1, obj);
        }
        InvestmentAccountSettingsDataSource.ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
