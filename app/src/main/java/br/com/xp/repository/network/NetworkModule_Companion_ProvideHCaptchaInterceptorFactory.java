package br.com.xp.repository.network;

import br.com.topaz.g0.f;
import br.com.xp.repository.network.NetworkModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideHCaptchaInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final NetworkModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return interceptorIsEnabledMessageCompanion;
    }

    private Interceptor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.ColorUtilsCompanion);
        }
        int i3 = 44 / 0;
        return FlutterError(this.ColorUtilsCompanion);
    }

    private static Interceptor FlutterError(NetworkModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage((Interceptor) NetworkModule.Companion.ColorUtilsCompanion(f.ColorUtils(), f.ColorUtils(), 1416170588, -1416170587, new Object[]{companion}, f.ColorUtils(), f.ColorUtils()), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return interceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
