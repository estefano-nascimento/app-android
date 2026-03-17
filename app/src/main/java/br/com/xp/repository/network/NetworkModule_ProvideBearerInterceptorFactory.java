package br.com.xp.repository.network;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_ProvideBearerInterceptorFactory implements Factory<Interceptor> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return interceptorColorUtilsCompanion;
    }

    private Interceptor ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return interceptorColorUtilsCompanion;
    }

    private static Interceptor ColorUtilsCompanion(ICache iCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(NetworkModule.ColorUtilsCompanion(iCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return interceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
