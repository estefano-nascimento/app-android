package br.com.xp.repository.network;

import android.app.Application;
import br.com.xp.repository.network.NetworkModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideChuckInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Application> ColorUtilsCompanion;
    private final NetworkModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return interceptorIsEnabledMessageCompanion;
    }

    private Interceptor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return interceptorFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Interceptor FlutterError(NetworkModule.Companion companion, Application application) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(application), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return interceptor;
    }
}
