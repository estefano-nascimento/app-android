package br.com.xpinc.financeui.bankcontacts.detail.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.financeui.bankcontacts.detail.di.BankContactDetailModule;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BankContactDetailModule_Companion_ProvideTEDToOtherOwnershipFeatureFlagFactory implements Factory<ITEDFeatureFlag> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ICache> FlutterError;
    private final BankContactDetailModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlagIsEnabledMessage;
    }

    private ITEDFeatureFlag IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessage, this.FlutterError.get());
        }
        IsEnabledMessage(this.IsEnabledMessage, this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITEDFeatureFlag IsEnabledMessage(BankContactDetailModule.Companion companion, ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlag = (ITEDFeatureFlag) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(iCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlag;
    }
}
