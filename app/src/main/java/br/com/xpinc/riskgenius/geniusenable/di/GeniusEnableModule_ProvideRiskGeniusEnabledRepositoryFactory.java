package br.com.xpinc.riskgenius.geniusenable.di;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepository;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GeniusEnableModule_ProvideRiskGeniusEnabledRepositoryFactory implements Factory<RiskGeniusEnabledRepository> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<CustomerRiskGeniusDataSource> ColorUtils;
    private final Provider<CustomerRiskGeniusDataSource> ColorUtilsCompanion;
    private final Provider<RemoteConfig> FlutterError;
    private final GeniusEnableModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RiskGeniusEnabledRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessage, this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        }
        FlutterError(this.IsEnabledMessage, this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RiskGeniusEnabledRepository FlutterError(GeniusEnableModule geniusEnableModule, RemoteConfig remoteConfig, CustomerRiskGeniusDataSource customerRiskGeniusDataSource, CustomerRiskGeniusDataSource customerRiskGeniusDataSource2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusEnabledRepository riskGeniusEnabledRepository = (RiskGeniusEnabledRepository) Preconditions.IsEnabledMessage(geniusEnableModule.FlutterError(remoteConfig, customerRiskGeniusDataSource, customerRiskGeniusDataSource2), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return riskGeniusEnabledRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
