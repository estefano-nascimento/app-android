package br.com.xp.repository.network;

import android.content.Context;
import br.com.xp.repository.network.NetworkModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideDebugResponsesInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Context> contextProvider;
    private final NetworkModule.Companion module;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = get();
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return interceptor;
    }

    public NetworkModule_Companion_ProvideDebugResponsesInterceptorFactory(NetworkModule.Companion companion, Provider<Context> provider, Provider<SelectedEnvironment> provider2) {
        this.module = companion;
        this.contextProvider = provider;
        this.selectedEnvironmentProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final Interceptor get() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorProvideDebugResponsesInterceptor = provideDebugResponsesInterceptor(this.module, this.contextProvider.get(), this.selectedEnvironmentProvider.get());
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return interceptorProvideDebugResponsesInterceptor;
    }

    public static NetworkModule_Companion_ProvideDebugResponsesInterceptorFactory create(NetworkModule.Companion companion, Provider<Context> provider, Provider<SelectedEnvironment> provider2) {
        int i = 2 % 2;
        NetworkModule_Companion_ProvideDebugResponsesInterceptorFactory networkModule_Companion_ProvideDebugResponsesInterceptorFactory = new NetworkModule_Companion_ProvideDebugResponsesInterceptorFactory(companion, provider, provider2);
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return networkModule_Companion_ProvideDebugResponsesInterceptorFactory;
    }

    public static Interceptor provideDebugResponsesInterceptor(NetworkModule.Companion companion, Context context, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(companion.ColorUtils(context, selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return interceptor;
    }
}
