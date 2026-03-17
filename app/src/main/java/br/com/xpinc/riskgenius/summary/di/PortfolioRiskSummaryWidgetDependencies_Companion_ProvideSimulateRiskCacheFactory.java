package br.com.xpinc.riskgenius.summary.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.summary.di.PortfolioRiskSummaryWidgetDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PortfolioRiskSummaryWidgetDependencies_Companion_ProvideSimulateRiskCacheFactory implements Factory<SimulateRiskCache> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessage;
    private final PortfolioRiskSummaryWidgetDependencies.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCacheFlutterError = FlutterError();
        int i4 = FlutterError + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskCacheFlutterError;
    }

    private SimulateRiskCache FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        }
        int i3 = 52 / 0;
        return IsEnabledMessage(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
    }

    private static SimulateRiskCache IsEnabledMessage(PortfolioRiskSummaryWidgetDependencies.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCache = (SimulateRiskCache) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return simulateRiskCache;
    }
}
