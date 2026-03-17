package br.com.xpinc.riskgenius.geniusenable.data.datasource;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LocalCustomerRiskGeniusDataSource_Factory implements Factory<LocalCustomerRiskGeniusDataSource> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<ICache> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSourceFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return localCustomerRiskGeniusDataSourceFlutterError;
    }

    private LocalCustomerRiskGeniusDataSource FlutterError() {
        int i = 2 % 2;
        LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource = new LocalCustomerRiskGeniusDataSource(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return localCustomerRiskGeniusDataSource;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
