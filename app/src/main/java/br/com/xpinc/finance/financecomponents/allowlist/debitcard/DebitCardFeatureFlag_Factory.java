package br.com.xpinc.finance.financecomponents.allowlist.debitcard;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DebitCardFeatureFlag_Factory implements Factory<DebitCardFeatureFlag> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ICache> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DebitCardFeatureFlag debitCardFeatureFlagIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return debitCardFeatureFlagIsEnabledMessageCompanion;
    }

    private DebitCardFeatureFlag_Factory(Provider<ICache> provider) {
        this.ColorUtils = provider;
    }

    private DebitCardFeatureFlag IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DebitCardFeatureFlag debitCardFeatureFlag = new DebitCardFeatureFlag(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return debitCardFeatureFlag;
    }

    public static DebitCardFeatureFlag_Factory ColorUtilsCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        DebitCardFeatureFlag_Factory debitCardFeatureFlag_Factory = new DebitCardFeatureFlag_Factory(provider);
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
        return debitCardFeatureFlag_Factory;
    }
}
