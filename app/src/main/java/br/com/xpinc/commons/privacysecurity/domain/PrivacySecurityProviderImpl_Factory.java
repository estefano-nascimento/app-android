package br.com.xpinc.commons.privacysecurity.domain;

import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityCache;
import br.com.xpinc.commons.privacysecurity.data.PrivacySecurityRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PrivacySecurityProviderImpl_Factory implements Factory<PrivacySecurityProviderImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<PrivacySecurityCache> ColorUtilsCompanion;
    private final Provider<PrivacySecurityRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PrivacySecurityProviderImpl privacySecurityProviderImplIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            privacySecurityProviderImplIsEnabledMessage = IsEnabledMessage();
            int i3 = 60 / 0;
        } else {
            privacySecurityProviderImplIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return privacySecurityProviderImplIsEnabledMessage;
    }

    private PrivacySecurityProviderImpl_Factory(Provider<PrivacySecurityRepository> provider, Provider<PrivacySecurityCache> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private PrivacySecurityProviderImpl IsEnabledMessage() {
        int i = 2 % 2;
        PrivacySecurityProviderImpl privacySecurityProviderImpl = new PrivacySecurityProviderImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return privacySecurityProviderImpl;
        }
        throw null;
    }

    public static PrivacySecurityProviderImpl_Factory ColorUtils(Provider<PrivacySecurityRepository> provider, Provider<PrivacySecurityCache> provider2) {
        int i = 2 % 2;
        PrivacySecurityProviderImpl_Factory privacySecurityProviderImpl_Factory = new PrivacySecurityProviderImpl_Factory(provider, provider2);
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
        return privacySecurityProviderImpl_Factory;
    }
}
