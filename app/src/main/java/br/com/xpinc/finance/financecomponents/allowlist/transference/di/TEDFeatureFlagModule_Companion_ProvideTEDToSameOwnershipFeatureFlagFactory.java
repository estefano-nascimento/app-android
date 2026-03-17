package br.com.xpinc.finance.financecomponents.allowlist.transference.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.transference.di.TEDFeatureFlagModule;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TEDFeatureFlagModule_Companion_ProvideTEDToSameOwnershipFeatureFlagFactory implements Factory<ITEDFeatureFlag> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ICache> ColorUtils;
    private final TEDFeatureFlagModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iTEDFeatureFlagFlutterError;
        }
        throw null;
    }

    private ITEDFeatureFlag FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.IsEnabledMessage, this.ColorUtils.get());
        }
        ColorUtils(this.IsEnabledMessage, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITEDFeatureFlag ColorUtils(TEDFeatureFlagModule.Companion companion, ICache iCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlag = (ITEDFeatureFlag) Preconditions.IsEnabledMessage(companion.FlutterError(iCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlag;
    }
}
