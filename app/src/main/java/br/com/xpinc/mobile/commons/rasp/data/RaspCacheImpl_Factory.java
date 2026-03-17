package br.com.xpinc.mobile.commons.rasp.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RaspCacheImpl_Factory implements Factory<RaspCacheImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RaspCacheImpl raspCacheImplColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            raspCacheImplColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 84 / 0;
        } else {
            raspCacheImplColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return raspCacheImplColorUtilsCompanion;
        }
        throw null;
    }

    private RaspCacheImpl_Factory(Provider<ICache> provider) {
        this.IsEnabledMessage = provider;
    }

    private RaspCacheImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        RaspCacheImpl raspCacheImpl = new RaspCacheImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return raspCacheImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static RaspCacheImpl_Factory IsEnabledMessage(Provider<ICache> provider) {
        int i = 2 % 2;
        RaspCacheImpl_Factory raspCacheImpl_Factory = new RaspCacheImpl_Factory(provider);
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return raspCacheImpl_Factory;
    }
}
