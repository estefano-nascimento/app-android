package br.com.xpinc.mobile.commons.network.di;

import android.content.Context;
import br.com.xpinc.mobile.commons.network.di.CommonsNetworkInterceptorsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkInterceptorsModule_Companion_ProvidesLoggerInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final CommonsNetworkInterceptorsModule.Companion ColorUtils;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return interceptorFlutterError;
    }

    private Interceptor FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptorFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return interceptorFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Interceptor FlutterError(CommonsNetworkInterceptorsModule.Companion companion, Context context) {
        Interceptor interceptor;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            interceptor = (Interceptor) objIsEnabledMessage;
            int i4 = 79 / 0;
        } else {
            interceptor = (Interceptor) objIsEnabledMessage;
        }
        int i5 = FlutterError + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return interceptor;
    }
}
