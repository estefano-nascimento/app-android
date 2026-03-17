package br.com.xp.shared.repositories.remoteConfig;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RemoteConfigRepositoryImpl_Factory implements Factory<RemoteConfigRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RemoteConfigRepositoryImpl remoteConfigRepositoryImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            remoteConfigRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 31 / 0;
        } else {
            remoteConfigRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return remoteConfigRepositoryImplIsEnabledMessageCompanion;
    }

    private RemoteConfigRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = new RemoteConfigRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return remoteConfigRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
