package br.com.xpinc.treasury.main.data;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryRemoteConfigImpl_Factory implements Factory<TreasuryRemoteConfigImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryRemoteConfigImpl treasuryRemoteConfigImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryRemoteConfigImplIsEnabledMessageCompanion;
    }

    private TreasuryRemoteConfigImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TreasuryRemoteConfigImpl treasuryRemoteConfigImpl = new TreasuryRemoteConfigImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return treasuryRemoteConfigImpl;
    }
}
