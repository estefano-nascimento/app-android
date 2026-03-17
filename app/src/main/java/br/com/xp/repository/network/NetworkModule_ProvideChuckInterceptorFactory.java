package br.com.xp.repository.network;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvideChuckInterceptorFactory implements Factory<Interceptor> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Application> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NetworkModule_ProvideChuckInterceptorFactory(Provider<Application> provider) {
        this.ColorUtils = provider;
    }

    private Interceptor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Interceptor interceptorFlutterError = FlutterError(this.ColorUtils.get());
        int i3 = IsEnabledMessage + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 77 / 0;
        }
        return interceptorFlutterError;
    }

    public static NetworkModule_ProvideChuckInterceptorFactory IsEnabledMessageCompanion(Provider<Application> provider) {
        int i = 2 % 2;
        NetworkModule_ProvideChuckInterceptorFactory networkModule_ProvideChuckInterceptorFactory = new NetworkModule_ProvideChuckInterceptorFactory(provider);
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
        return networkModule_ProvideChuckInterceptorFactory;
    }

    private static Interceptor FlutterError(Application application) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(NetworkModule.IsEnabledMessageCompanion(application), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        int i5 = IsEnabledMessage + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return interceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
