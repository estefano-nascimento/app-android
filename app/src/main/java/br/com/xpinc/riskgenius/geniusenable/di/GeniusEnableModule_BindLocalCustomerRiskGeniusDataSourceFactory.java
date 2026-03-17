package br.com.xpinc.riskgenius.geniusenable.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GeniusEnableModule_BindLocalCustomerRiskGeniusDataSourceFactory implements Factory<CustomerRiskGeniusDataSource> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final GeniusEnableModule ColorUtilsCompanion;
    private final Provider<ICache> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CustomerRiskGeniusDataSource customerRiskGeniusDataSourceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return customerRiskGeniusDataSourceIsEnabledMessage;
    }

    private CustomerRiskGeniusDataSource IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CustomerRiskGeniusDataSource customerRiskGeniusDataSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return customerRiskGeniusDataSourceIsEnabledMessageCompanion;
    }

    private static CustomerRiskGeniusDataSource IsEnabledMessageCompanion(GeniusEnableModule geniusEnableModule, ICache iCache, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CustomerRiskGeniusDataSource customerRiskGeniusDataSource = (CustomerRiskGeniusDataSource) Preconditions.IsEnabledMessage(geniusEnableModule.FlutterError(iCache, customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return customerRiskGeniusDataSource;
    }
}
