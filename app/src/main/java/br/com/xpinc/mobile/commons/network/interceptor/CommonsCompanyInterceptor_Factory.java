package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsCompanyInterceptor_Factory implements Factory<CommonsCompanyInterceptor> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<SelectedFlavor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsCompanyInterceptor commonsCompanyInterceptorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return commonsCompanyInterceptorColorUtilsCompanion;
    }

    private CommonsCompanyInterceptor_Factory(Provider<CustomerCache> provider, Provider<SelectedFlavor> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private CommonsCompanyInterceptor ColorUtilsCompanion() {
        int i = 2 % 2;
        CommonsCompanyInterceptor commonsCompanyInterceptor = new CommonsCompanyInterceptor(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return commonsCompanyInterceptor;
    }

    public static CommonsCompanyInterceptor_Factory ColorUtilsCompanion(Provider<CustomerCache> provider, Provider<SelectedFlavor> provider2) {
        int i = 2 % 2;
        CommonsCompanyInterceptor_Factory commonsCompanyInterceptor_Factory = new CommonsCompanyInterceptor_Factory(provider, provider2);
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return commonsCompanyInterceptor_Factory;
    }
}
