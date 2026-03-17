package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import io.reactivex.functions.Function;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountSettingsDataSource$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = DigitalAccountSettingsDataSource.IsEnabledMessage(this.ColorUtilsCompanion, obj);
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessage;
    }
}
