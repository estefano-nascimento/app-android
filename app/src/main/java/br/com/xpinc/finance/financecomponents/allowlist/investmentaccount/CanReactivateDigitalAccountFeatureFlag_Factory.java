package br.com.xpinc.finance.financecomponents.allowlist.investmentaccount;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CanReactivateDigitalAccountFeatureFlag_Factory implements Factory<CanReactivateDigitalAccountFeatureFlag> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ICache> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        CanReactivateDigitalAccountFeatureFlag canReactivateDigitalAccountFeatureFlagIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            canReactivateDigitalAccountFeatureFlagIsEnabledMessage = IsEnabledMessage();
            int i3 = 84 / 0;
        } else {
            canReactivateDigitalAccountFeatureFlagIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return canReactivateDigitalAccountFeatureFlagIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CanReactivateDigitalAccountFeatureFlag_Factory(Provider<ICache> provider) {
        this.ColorUtils = provider;
    }

    private CanReactivateDigitalAccountFeatureFlag IsEnabledMessage() {
        int i = 2 % 2;
        CanReactivateDigitalAccountFeatureFlag canReactivateDigitalAccountFeatureFlag = new CanReactivateDigitalAccountFeatureFlag(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return canReactivateDigitalAccountFeatureFlag;
    }

    public static CanReactivateDigitalAccountFeatureFlag_Factory IsEnabledMessageCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        CanReactivateDigitalAccountFeatureFlag_Factory canReactivateDigitalAccountFeatureFlag_Factory = new CanReactivateDigitalAccountFeatureFlag_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 89 / 0;
        }
        return canReactivateDigitalAccountFeatureFlag_Factory;
    }
}
