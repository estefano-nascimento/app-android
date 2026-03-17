package br.com.xpinc.riskgenius.geniusenable.di;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import br.com.xpinc.riskgenius.geniusenable.data.service.GeniusValidationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GeniusEnableModule_ProvideRemoteCustomerRiskGeniusDataSourceFactory implements Factory<CustomerRiskGeniusDataSource> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final GeniusEnableModule ColorUtilsCompanion;
    private final Provider<GeniusValidationService> FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CustomerRiskGeniusDataSource customerRiskGeniusDataSourceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return customerRiskGeniusDataSourceColorUtilsCompanion;
    }

    private CustomerRiskGeniusDataSource ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static CustomerRiskGeniusDataSource FlutterError(GeniusEnableModule geniusEnableModule, RemoteConfig remoteConfig, GeniusValidationService geniusValidationService, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CustomerRiskGeniusDataSource customerRiskGeniusDataSource = (CustomerRiskGeniusDataSource) Preconditions.IsEnabledMessage(geniusEnableModule.IsEnabledMessage(remoteConfig, geniusValidationService, str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = WakelockPlusApiCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return customerRiskGeniusDataSource;
    }
}
