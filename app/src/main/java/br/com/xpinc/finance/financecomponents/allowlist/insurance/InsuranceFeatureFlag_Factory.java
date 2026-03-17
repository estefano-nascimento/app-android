package br.com.xpinc.finance.financecomponents.allowlist.insurance;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class InsuranceFeatureFlag_Factory implements Factory<InsuranceFeatureFlag> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InsuranceFeatureFlag insuranceFeatureFlagColorUtils = ColorUtils();
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return insuranceFeatureFlagColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InsuranceFeatureFlag_Factory(Provider<ICache> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private InsuranceFeatureFlag ColorUtils() {
        int i = 2 % 2;
        InsuranceFeatureFlag insuranceFeatureFlag = new InsuranceFeatureFlag(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return insuranceFeatureFlag;
    }

    public static InsuranceFeatureFlag_Factory ColorUtils(Provider<ICache> provider) {
        int i = 2 % 2;
        InsuranceFeatureFlag_Factory insuranceFeatureFlag_Factory = new InsuranceFeatureFlag_Factory(provider);
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return insuranceFeatureFlag_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
