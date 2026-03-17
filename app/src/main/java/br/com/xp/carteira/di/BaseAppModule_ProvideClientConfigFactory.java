package br.com.xp.carteira.di;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class BaseAppModule_ProvideClientConfigFactory implements Factory<RiskGeniusModulesInitializer> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final BaseAppModule FlutterError;
    private final Provider<XpRiskGeniusConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        RiskGeniusModulesInitializer riskGeniusModulesInitializerFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 105;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return riskGeniusModulesInitializerFlutterError;
        }
        throw null;
    }

    private BaseAppModule_ProvideClientConfigFactory(BaseAppModule baseAppModule, Provider<XpRiskGeniusConfig> provider, Provider<IReporter> provider2, Provider<IAnalytics> provider3) {
        this.FlutterError = baseAppModule;
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
    }

    private RiskGeniusModulesInitializer FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = WakelockPlusApiCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializerIsEnabledMessage;
    }

    public static BaseAppModule_ProvideClientConfigFactory FlutterError(BaseAppModule baseAppModule, Provider<XpRiskGeniusConfig> provider, Provider<IReporter> provider2, Provider<IAnalytics> provider3) {
        int i = 2 % 2;
        BaseAppModule_ProvideClientConfigFactory baseAppModule_ProvideClientConfigFactory = new BaseAppModule_ProvideClientConfigFactory(baseAppModule, provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return baseAppModule_ProvideClientConfigFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RiskGeniusModulesInitializer IsEnabledMessage(BaseAppModule baseAppModule, XpRiskGeniusConfig xpRiskGeniusConfig, IReporter iReporter, IAnalytics iAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializer = (RiskGeniusModulesInitializer) Preconditions.IsEnabledMessage(baseAppModule.FlutterError(xpRiskGeniusConfig, iReporter, iAnalytics), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = WakelockPlusApiCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return riskGeniusModulesInitializer;
    }
}
