package br.com.xp.repository.network;

import br.com.topaz.g0.f;
import br.com.xp.repository.network.NetworkModule;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideBearerInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final NetworkModule.Companion IsEnabledMessage;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return interceptorIsEnabledMessageCompanion;
    }

    private Interceptor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return interceptorIsEnabledMessage;
    }

    private static Interceptor IsEnabledMessage(NetworkModule.Companion companion, ICache iCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage((Interceptor) NetworkModule.Companion.ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), -1176226409, 1176226411, new Object[]{companion, iCache}, f.ColorUtils(), f.ColorUtils()), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = ColorUtilsCompanion + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 26 / 0;
        }
        return interceptor;
    }
}
