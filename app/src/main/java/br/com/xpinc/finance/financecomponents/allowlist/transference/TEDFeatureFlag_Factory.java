package br.com.xpinc.finance.financecomponents.allowlist.transference;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TEDFeatureFlag_Factory implements Factory<TEDFeatureFlag> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ICache> ColorUtilsCompanion;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TEDFeatureFlag tEDFeatureFlagIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return tEDFeatureFlagIsEnabledMessageCompanion;
    }

    private TEDFeatureFlag IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TEDFeatureFlag tEDFeatureFlag = new TEDFeatureFlag(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return tEDFeatureFlag;
    }
}
