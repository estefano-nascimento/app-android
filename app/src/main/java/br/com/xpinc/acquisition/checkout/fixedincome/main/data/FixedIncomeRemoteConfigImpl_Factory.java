package br.com.xpinc.acquisition.checkout.fixedincome.main.data;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeRemoteConfigImpl_Factory implements Factory<FixedIncomeRemoteConfigImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeRemoteConfigImpl fixedIncomeRemoteConfigImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeRemoteConfigImplIsEnabledMessageCompanion;
    }

    private FixedIncomeRemoteConfigImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FixedIncomeRemoteConfigImpl fixedIncomeRemoteConfigImpl = new FixedIncomeRemoteConfigImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return fixedIncomeRemoteConfigImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
