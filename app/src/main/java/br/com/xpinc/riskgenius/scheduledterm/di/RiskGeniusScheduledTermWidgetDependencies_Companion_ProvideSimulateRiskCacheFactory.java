package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusScheduledTermWidgetDependencies_Companion_ProvideSimulateRiskCacheFactory implements Factory<SimulateRiskCache> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<XpRiskGeniusSdk> ColorUtilsCompanion;
    private final RiskGeniusScheduledTermWidgetDependencies.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        SimulateRiskCache simulateRiskCacheColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 54 / 0;
        }
        return simulateRiskCacheColorUtilsCompanion;
    }

    private SimulateRiskCache ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.FlutterError, this.ColorUtilsCompanion.get());
        }
        int i3 = 31 / 0;
        return IsEnabledMessage(this.FlutterError, this.ColorUtilsCompanion.get());
    }

    private static SimulateRiskCache IsEnabledMessage(RiskGeniusScheduledTermWidgetDependencies.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCache = (SimulateRiskCache) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskCache;
    }
}
