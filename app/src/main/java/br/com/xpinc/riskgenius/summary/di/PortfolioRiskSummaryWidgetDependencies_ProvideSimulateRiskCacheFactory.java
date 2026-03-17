package br.com.xpinc.riskgenius.summary.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PortfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory implements Factory<SimulateRiskCache> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<XpRiskGeniusSdk> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCacheFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskCacheFlutterError;
    }

    private PortfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory(Provider<XpRiskGeniusSdk> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SimulateRiskCache FlutterError() {
        SimulateRiskCache simulateRiskCacheColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            simulateRiskCacheColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
            int i3 = 81 / 0;
        } else {
            simulateRiskCacheColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        }
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return simulateRiskCacheColorUtilsCompanion;
        }
        throw null;
    }

    public static PortfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory ColorUtils(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        PortfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory portfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory = new PortfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory(provider);
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return portfolioRiskSummaryWidgetDependencies_ProvideSimulateRiskCacheFactory;
    }

    private static SimulateRiskCache ColorUtilsCompanion(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(PortfolioRiskSummaryWidgetDependencies.ColorUtilsCompanion(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        SimulateRiskCache simulateRiskCache = (SimulateRiskCache) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskCache;
    }
}
