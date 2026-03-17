package br.com.xpinc.platform.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformProviderCacheImpl_Factory implements Factory<PlatformProviderCacheImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<ICache> cacheProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PlatformProviderCacheImpl platformProviderCacheImpl = get();
        int i4 = IsEnabledMessage + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return platformProviderCacheImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public PlatformProviderCacheImpl_Factory(Provider<ICache> provider) {
        this.cacheProvider = provider;
    }

    @Override // javax.inject.Provider
    public final PlatformProviderCacheImpl get() {
        int i = 2 % 2;
        PlatformProviderCacheImpl platformProviderCacheImpl = new PlatformProviderCacheImpl(this.cacheProvider.get());
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return platformProviderCacheImpl;
    }

    public static PlatformProviderCacheImpl_Factory create(Provider<ICache> provider) {
        int i = 2 % 2;
        PlatformProviderCacheImpl_Factory platformProviderCacheImpl_Factory = new PlatformProviderCacheImpl_Factory(provider);
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return platformProviderCacheImpl_Factory;
    }

    public static PlatformProviderCacheImpl newInstance(ICache iCache) {
        int i = 2 % 2;
        PlatformProviderCacheImpl platformProviderCacheImpl = new PlatformProviderCacheImpl(iCache);
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return platformProviderCacheImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
