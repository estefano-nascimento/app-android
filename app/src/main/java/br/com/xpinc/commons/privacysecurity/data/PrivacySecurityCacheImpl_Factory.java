package br.com.xpinc.commons.privacysecurity.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PrivacySecurityCacheImpl_Factory implements Factory<PrivacySecurityCacheImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ICache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PrivacySecurityCacheImpl privacySecurityCacheImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return privacySecurityCacheImplIsEnabledMessage;
        }
        throw null;
    }

    private PrivacySecurityCacheImpl_Factory(Provider<ICache> provider) {
        this.FlutterError = provider;
    }

    private PrivacySecurityCacheImpl IsEnabledMessage() {
        int i = 2 % 2;
        PrivacySecurityCacheImpl privacySecurityCacheImpl = new PrivacySecurityCacheImpl(this.FlutterError.get());
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return privacySecurityCacheImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PrivacySecurityCacheImpl_Factory ColorUtils(Provider<ICache> provider) {
        int i = 2 % 2;
        PrivacySecurityCacheImpl_Factory privacySecurityCacheImpl_Factory = new PrivacySecurityCacheImpl_Factory(provider);
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return privacySecurityCacheImpl_Factory;
        }
        throw null;
    }
}
