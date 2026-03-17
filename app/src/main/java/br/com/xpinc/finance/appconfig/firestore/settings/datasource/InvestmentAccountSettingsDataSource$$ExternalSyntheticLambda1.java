package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import io.reactivex.functions.Function;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class InvestmentAccountSettingsDataSource$$ExternalSyntheticLambda1 implements Function {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        List listIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            listIsEnabledMessage = InvestmentAccountSettingsDataSource.IsEnabledMessage(this.ColorUtils, obj);
            int i3 = 15 / 0;
        } else {
            listIsEnabledMessage = InvestmentAccountSettingsDataSource.IsEnabledMessage(this.ColorUtils, obj);
        }
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return listIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
