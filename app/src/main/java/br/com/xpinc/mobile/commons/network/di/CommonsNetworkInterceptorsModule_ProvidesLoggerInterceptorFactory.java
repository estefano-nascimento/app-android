package br.com.xpinc.mobile.commons.network.di;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory implements Factory<Interceptor> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        Interceptor interceptorColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return interceptorColorUtilsCompanion;
    }

    private CommonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory(Provider<Context> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private Interceptor ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        }
        ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        throw null;
    }

    public static CommonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory IsEnabledMessage(Provider<Context> provider) {
        int i = 2 % 2;
        CommonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory commonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory = new CommonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory(provider);
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return commonsNetworkInterceptorsModule_ProvidesLoggerInterceptorFactory;
    }

    private static Interceptor ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Interceptor interceptor = (Interceptor) Preconditions.IsEnabledMessage(CommonsNetworkInterceptorsModule.ColorUtils(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return interceptor;
    }
}
