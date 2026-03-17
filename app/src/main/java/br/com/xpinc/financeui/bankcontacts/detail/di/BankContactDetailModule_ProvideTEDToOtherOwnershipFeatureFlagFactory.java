package br.com.xpinc.financeui.bankcontacts.detail.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory implements Factory<ITEDFeatureFlag> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ICache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        ITEDFeatureFlag iTEDFeatureFlagColorUtils = ColorUtils();
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iTEDFeatureFlagColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private BankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory(Provider<ICache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private ITEDFeatureFlag ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlagFlutterError;
    }

    public static BankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory IsEnabledMessage(Provider<ICache> provider) {
        int i = 2 % 2;
        BankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory bankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory = new BankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory(provider);
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return bankContactDetailModule_ProvideTEDToOtherOwnershipFeatureFlagFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITEDFeatureFlag FlutterError(ICache iCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(BankContactDetailModule.ColorUtils(iCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ITEDFeatureFlag) objIsEnabledMessage;
        }
        throw null;
    }
}
