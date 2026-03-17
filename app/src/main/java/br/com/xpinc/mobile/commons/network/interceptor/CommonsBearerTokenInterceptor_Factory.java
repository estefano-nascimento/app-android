package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsBearerTokenInterceptor_Factory implements Factory<CommonsBearerTokenInterceptor> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> IsEnabledMessage;
    private final Provider<BearerProviderSession> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private CommonsBearerTokenInterceptor_Factory(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private CommonsBearerTokenInterceptor ColorUtils() {
        int i = 2 % 2;
        CommonsBearerTokenInterceptor commonsBearerTokenInterceptor = new CommonsBearerTokenInterceptor(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsBearerTokenInterceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CommonsBearerTokenInterceptor_Factory IsEnabledMessage(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2) {
        int i = 2 % 2;
        CommonsBearerTokenInterceptor_Factory commonsBearerTokenInterceptor_Factory = new CommonsBearerTokenInterceptor_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return commonsBearerTokenInterceptor_Factory;
    }
}
