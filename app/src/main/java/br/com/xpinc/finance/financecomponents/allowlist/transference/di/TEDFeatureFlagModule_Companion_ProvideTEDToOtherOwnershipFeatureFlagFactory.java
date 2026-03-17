package br.com.xpinc.finance.financecomponents.allowlist.transference.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.transference.di.TEDFeatureFlagModule;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TEDFeatureFlagModule_Companion_ProvideTEDToOtherOwnershipFeatureFlagFactory implements Factory<ITEDFeatureFlag> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final TEDFeatureFlagModule.Companion ColorUtilsCompanion;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ITEDFeatureFlag iTEDFeatureFlagFlutterError = FlutterError();
        int i3 = ColorUtils + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 66 / 0;
        }
        return iTEDFeatureFlagFlutterError;
    }

    private ITEDFeatureFlag FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iTEDFeatureFlagIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITEDFeatureFlag IsEnabledMessageCompanion(TEDFeatureFlagModule.Companion companion, ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlag = (ITEDFeatureFlag) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(iCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlag;
    }
}
