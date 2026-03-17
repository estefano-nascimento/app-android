package br.com.xpinc.commons.privacysecurity.data;

import br.com.xpinc.commons.privacysecurity.data.service.PrivacySecurityService;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PrivacySecurityRepositoryImpl_Factory implements Factory<PrivacySecurityRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<PrivacySecurityService> FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private PrivacySecurityRepositoryImpl_Factory(Provider<PrivacySecurityService> provider, Provider<RemoteConfig> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private PrivacySecurityRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        PrivacySecurityRepositoryImpl privacySecurityRepositoryImpl = new PrivacySecurityRepositoryImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return privacySecurityRepositoryImpl;
    }

    public static PrivacySecurityRepositoryImpl_Factory ColorUtilsCompanion(Provider<PrivacySecurityService> provider, Provider<RemoteConfig> provider2) {
        int i = 2 % 2;
        PrivacySecurityRepositoryImpl_Factory privacySecurityRepositoryImpl_Factory = new PrivacySecurityRepositoryImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return privacySecurityRepositoryImpl_Factory;
    }
}
