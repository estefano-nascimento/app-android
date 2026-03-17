package br.com.xpinc.mobile.commons.session.customer.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CustomerCacheImpl_Factory implements Factory<CustomerCacheImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<FirebaseCrashlytics> ColorUtilsCompanion;
    private final Provider<BearerProviderSession> IsEnabledMessage;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CustomerCacheImpl customerCacheImplFlutterError = FlutterError();
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return customerCacheImplFlutterError;
    }

    private CustomerCacheImpl_Factory(Provider<ICache> provider, Provider<BearerProviderSession> provider2, Provider<FirebaseCrashlytics> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private CustomerCacheImpl FlutterError() {
        int i = 2 % 2;
        CustomerCacheImpl customerCacheImpl = new CustomerCacheImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return customerCacheImpl;
    }

    public static CustomerCacheImpl_Factory ColorUtilsCompanion(Provider<ICache> provider, Provider<BearerProviderSession> provider2, Provider<FirebaseCrashlytics> provider3) {
        int i = 2 % 2;
        CustomerCacheImpl_Factory customerCacheImpl_Factory = new CustomerCacheImpl_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return customerCacheImpl_Factory;
    }
}
