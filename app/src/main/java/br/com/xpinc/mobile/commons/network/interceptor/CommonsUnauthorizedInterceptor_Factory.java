package br.com.xpinc.mobile.commons.network.interceptor;

import android.content.Context;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsUnauthorizedInterceptor_Factory implements Factory<CommonsUnauthorizedInterceptor> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<UnauthorizedMutex> IsEnabledMessage;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsUnauthorizedInterceptor commonsUnauthorizedInterceptorIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return commonsUnauthorizedInterceptorIsEnabledMessage;
    }

    private CommonsUnauthorizedInterceptor_Factory(Provider<RemoteConfig> provider, Provider<UnauthorizedMutex> provider2, Provider<Context> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private CommonsUnauthorizedInterceptor IsEnabledMessage() {
        int i = 2 % 2;
        CommonsUnauthorizedInterceptor commonsUnauthorizedInterceptor = new CommonsUnauthorizedInterceptor(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsUnauthorizedInterceptor;
        }
        throw null;
    }

    public static CommonsUnauthorizedInterceptor_Factory ColorUtilsCompanion(Provider<RemoteConfig> provider, Provider<UnauthorizedMutex> provider2, Provider<Context> provider3) {
        int i = 2 % 2;
        CommonsUnauthorizedInterceptor_Factory commonsUnauthorizedInterceptor_Factory = new CommonsUnauthorizedInterceptor_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return commonsUnauthorizedInterceptor_Factory;
    }
}
