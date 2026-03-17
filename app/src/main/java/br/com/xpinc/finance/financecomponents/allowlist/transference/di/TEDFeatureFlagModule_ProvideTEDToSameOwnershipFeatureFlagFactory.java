package br.com.xpinc.finance.financecomponents.allowlist.transference.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TEDFeatureFlagModule_ProvideTEDToSameOwnershipFeatureFlagFactory implements Factory<ITEDFeatureFlag> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagFlutterError = FlutterError();
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return iTEDFeatureFlagFlutterError;
    }

    private ITEDFeatureFlag FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        }
        int i3 = 60 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
    }

    private static ITEDFeatureFlag ColorUtilsCompanion(ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(TEDFeatureFlagModule.ColorUtilsCompanion(iCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ITEDFeatureFlag iTEDFeatureFlag = (ITEDFeatureFlag) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlag;
    }
}
