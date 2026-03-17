package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import br.com.xpinc.finance.financecomponents.allowlist.investmentaccount.CanReactivateDigitalAccountFeatureFlag;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountSettingsDataSource_Factory implements Factory<InvestmentAccountSettingsDataSource> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CanReactivateDigitalAccountFeatureFlag> FlutterError;
    private final Provider<IFirestore> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountSettingsDataSource investmentAccountSettingsDataSourceFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return investmentAccountSettingsDataSourceFlutterError;
    }

    private InvestmentAccountSettingsDataSource FlutterError() {
        int i = 2 % 2;
        InvestmentAccountSettingsDataSource investmentAccountSettingsDataSource = new InvestmentAccountSettingsDataSource(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountSettingsDataSource;
    }
}
