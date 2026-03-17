package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsUserInterceptor_Factory implements Factory<CommonsUserInterceptor> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<SelectedEnvironment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        CommonsUserInterceptor commonsUserInterceptorIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return commonsUserInterceptorIsEnabledMessage;
    }

    private CommonsUserInterceptor IsEnabledMessage() {
        int i = 2 % 2;
        CommonsUserInterceptor commonsUserInterceptor = new CommonsUserInterceptor(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 13 / 0;
        }
        return commonsUserInterceptor;
    }
}
