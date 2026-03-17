package br.com.xpinc.finance.financecomponents.allowlist.transference.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TEDFeatureFlagModule_ProvideTEDToOtherOwnershipFeatureFlagFactory implements Factory<ITEDFeatureFlag> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ICache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ITEDFeatureFlag iTEDFeatureFlagColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iTEDFeatureFlagColorUtils;
    }

    private ITEDFeatureFlag ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.ColorUtilsCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ITEDFeatureFlag iTEDFeatureFlagColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        int i3 = IsEnabledMessage + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iTEDFeatureFlagColorUtilsCompanion;
    }

    private static ITEDFeatureFlag ColorUtilsCompanion(ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlag = (ITEDFeatureFlag) Preconditions.IsEnabledMessage(TEDFeatureFlagModule.FlutterError(iCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return iTEDFeatureFlag;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
