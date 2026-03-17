package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import com.google.firebase.firestore.DocumentSnapshot;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class InvestmentAccountSettingsDataSource$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = InvestmentAccountSettingsDataSource.IsEnabledMessageCompanion((DocumentSnapshot) obj);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        return listIsEnabledMessageCompanion;
    }
}
