package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggle;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsEndpointToggleInterceptor_Factory implements Factory<CommonsEndpointToggleInterceptor> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<RemoteEndpointToggle> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CommonsEndpointToggleInterceptor commonsEndpointToggleInterceptorColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return commonsEndpointToggleInterceptorColorUtils;
    }

    private CommonsEndpointToggleInterceptor_Factory(Provider<RemoteEndpointToggle> provider) {
        this.ColorUtils = provider;
    }

    private CommonsEndpointToggleInterceptor ColorUtils() {
        int i = 2 % 2;
        CommonsEndpointToggleInterceptor commonsEndpointToggleInterceptor = new CommonsEndpointToggleInterceptor(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsEndpointToggleInterceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CommonsEndpointToggleInterceptor_Factory ColorUtilsCompanion(Provider<RemoteEndpointToggle> provider) {
        int i = 2 % 2;
        CommonsEndpointToggleInterceptor_Factory commonsEndpointToggleInterceptor_Factory = new CommonsEndpointToggleInterceptor_Factory(provider);
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return commonsEndpointToggleInterceptor_Factory;
    }
}
