package br.com.xp.repository.network;

import android.content.Context;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvideDebugResponsesInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Context> contextProvider;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = get();
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return interceptor;
    }

    public NetworkModule_ProvideDebugResponsesInterceptorFactory(Provider<Context> provider, Provider<SelectedEnvironment> provider2) {
        this.contextProvider = provider;
        this.selectedEnvironmentProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final Interceptor get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorProvideDebugResponsesInterceptor = provideDebugResponsesInterceptor(this.contextProvider.get(), this.selectedEnvironmentProvider.get());
        int i4 = ColorUtils + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return interceptorProvideDebugResponsesInterceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static NetworkModule_ProvideDebugResponsesInterceptorFactory create(Provider<Context> provider, Provider<SelectedEnvironment> provider2) {
        int i = 2 % 2;
        NetworkModule_ProvideDebugResponsesInterceptorFactory networkModule_ProvideDebugResponsesInterceptorFactory = new NetworkModule_ProvideDebugResponsesInterceptorFactory(provider, provider2);
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return networkModule_ProvideDebugResponsesInterceptorFactory;
    }

    public static Interceptor provideDebugResponsesInterceptor(Context context, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(NetworkModule.IsEnabledMessageCompanion(context, selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return interceptor;
        }
        throw null;
    }
}
