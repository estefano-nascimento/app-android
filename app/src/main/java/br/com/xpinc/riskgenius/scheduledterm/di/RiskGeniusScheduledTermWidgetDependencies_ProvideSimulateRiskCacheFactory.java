package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RiskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory implements Factory<SimulateRiskCache> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        SimulateRiskCache simulateRiskCacheColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            simulateRiskCacheColorUtils = ColorUtils();
            int i3 = 23 / 0;
        } else {
            simulateRiskCacheColorUtils = ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskCacheColorUtils;
    }

    private RiskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory(Provider<XpRiskGeniusSdk> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private SimulateRiskCache ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessageCompanion.get());
            throw null;
        }
        SimulateRiskCache simulateRiskCacheIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return simulateRiskCacheIsEnabledMessage;
    }

    public static RiskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory ColorUtilsCompanion(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        RiskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory riskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory = new RiskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory(provider);
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
        return riskGeniusScheduledTermWidgetDependencies_ProvideSimulateRiskCacheFactory;
    }

    private static SimulateRiskCache IsEnabledMessage(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCache = (SimulateRiskCache) Preconditions.IsEnabledMessage(RiskGeniusScheduledTermWidgetDependencies.IsEnabledMessageCompanion(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return simulateRiskCache;
    }
}
