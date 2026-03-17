package br.com.xpinc.mobile.commons.remoteconfig.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteConfigCacheImpl_Factory implements Factory<RemoteConfigCacheImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<ICache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RemoteConfigCacheImpl remoteConfigCacheImplColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            remoteConfigCacheImplColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 65 / 0;
        } else {
            remoteConfigCacheImplColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return remoteConfigCacheImplColorUtilsCompanion;
    }

    private RemoteConfigCacheImpl_Factory(Provider<ICache> provider) {
        this.FlutterError = provider;
    }

    private RemoteConfigCacheImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        RemoteConfigCacheImpl remoteConfigCacheImpl = new RemoteConfigCacheImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigCacheImpl;
    }

    public static RemoteConfigCacheImpl_Factory ColorUtils(Provider<ICache> provider) {
        int i = 2 % 2;
        RemoteConfigCacheImpl_Factory remoteConfigCacheImpl_Factory = new RemoteConfigCacheImpl_Factory(provider);
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return remoteConfigCacheImpl_Factory;
        }
        throw null;
    }
}
