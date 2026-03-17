package br.com.xp.repository.network;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvideHCaptchaInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final NetworkModule_ProvideHCaptchaInterceptorFactory IsEnabledMessageCompanion = new NetworkModule_ProvideHCaptchaInterceptorFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return interceptorColorUtils;
    }

    static {
        int i = ColorUtils + 117;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 52 / 0;
        }
    }

    private static Interceptor ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        Interceptor interceptorFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return interceptorFlutterError;
    }

    private static Interceptor FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(NetworkModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 6 / 0;
        }
        return interceptor;
    }

    public static NetworkModule_ProvideHCaptchaInterceptorFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        NetworkModule_ProvideHCaptchaInterceptorFactory networkModule_ProvideHCaptchaInterceptorFactory = IsEnabledMessageCompanion;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return networkModule_ProvideHCaptchaInterceptorFactory;
        }
        throw null;
    }
}
