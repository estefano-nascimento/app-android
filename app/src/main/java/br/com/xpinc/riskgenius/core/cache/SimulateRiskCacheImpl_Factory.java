package br.com.xpinc.riskgenius.core.cache;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SimulateRiskCacheImpl_Factory implements Factory<SimulateRiskCacheImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        SimulateRiskCacheImpl simulateRiskCacheImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return simulateRiskCacheImplColorUtilsCompanion;
        }
        throw null;
    }

    private SimulateRiskCacheImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        SimulateRiskCacheImpl simulateRiskCacheImpl = new SimulateRiskCacheImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return simulateRiskCacheImpl;
    }
}
