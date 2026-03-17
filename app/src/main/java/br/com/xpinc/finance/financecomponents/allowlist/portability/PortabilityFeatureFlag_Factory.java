package br.com.xpinc.finance.financecomponents.allowlist.portability;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PortabilityFeatureFlag_Factory implements Factory<PortabilityFeatureFlag> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ICache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PortabilityFeatureFlag portabilityFeatureFlagColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return portabilityFeatureFlagColorUtils;
    }

    private PortabilityFeatureFlag ColorUtils() {
        int i = 2 % 2;
        PortabilityFeatureFlag portabilityFeatureFlag = new PortabilityFeatureFlag(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return portabilityFeatureFlag;
    }
}
