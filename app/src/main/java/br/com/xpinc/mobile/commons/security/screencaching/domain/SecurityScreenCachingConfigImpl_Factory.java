package br.com.xpinc.mobile.commons.security.screencaching.domain;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SecurityScreenCachingConfigImpl_Factory implements Factory<SecurityScreenCachingConfigImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SecurityScreenCachingConfigImpl securityScreenCachingConfigImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return securityScreenCachingConfigImplIsEnabledMessageCompanion;
    }

    private SecurityScreenCachingConfigImpl_Factory(Provider<RemoteConfig> provider) {
        this.FlutterError = provider;
    }

    private SecurityScreenCachingConfigImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SecurityScreenCachingConfigImpl securityScreenCachingConfigImpl = new SecurityScreenCachingConfigImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return securityScreenCachingConfigImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SecurityScreenCachingConfigImpl_Factory IsEnabledMessageCompanion(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        SecurityScreenCachingConfigImpl_Factory securityScreenCachingConfigImpl_Factory = new SecurityScreenCachingConfigImpl_Factory(provider);
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return securityScreenCachingConfigImpl_Factory;
        }
        throw null;
    }
}
