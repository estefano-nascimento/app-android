package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsSubscriptionKeyInterceptor_Factory implements Factory<CommonsSubscriptionKeyInterceptor> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CommonsSubscriptionKeyInterceptor commonsSubscriptionKeyInterceptorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return commonsSubscriptionKeyInterceptorColorUtilsCompanion;
    }

    private CommonsSubscriptionKeyInterceptor_Factory(Provider<SelectedEnvironment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private CommonsSubscriptionKeyInterceptor ColorUtilsCompanion() {
        int i = 2 % 2;
        CommonsSubscriptionKeyInterceptor commonsSubscriptionKeyInterceptor = new CommonsSubscriptionKeyInterceptor(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return commonsSubscriptionKeyInterceptor;
    }

    public static CommonsSubscriptionKeyInterceptor_Factory FlutterError(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        CommonsSubscriptionKeyInterceptor_Factory commonsSubscriptionKeyInterceptor_Factory = new CommonsSubscriptionKeyInterceptor_Factory(provider);
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return commonsSubscriptionKeyInterceptor_Factory;
    }
}
