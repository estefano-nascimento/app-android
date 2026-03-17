package br.com.xpinc.mobile.commons.flutter.facade.customer;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CustomerChannelImpl_Factory implements Factory<CustomerChannelImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CustomerCache> customerCacheProvider;
    private final Provider<IReporter> reporterProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            get();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CustomerChannelImpl customerChannelImpl = get();
        int i3 = FlutterError + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return customerChannelImpl;
    }

    public CustomerChannelImpl_Factory(Provider<CustomerCache> provider, Provider<IReporter> provider2) {
        this.customerCacheProvider = provider;
        this.reporterProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final CustomerChannelImpl get() {
        int i = 2 % 2;
        CustomerChannelImpl customerChannelImpl = new CustomerChannelImpl(this.customerCacheProvider.get(), this.reporterProvider.get());
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return customerChannelImpl;
    }

    public static CustomerChannelImpl_Factory create(Provider<CustomerCache> provider, Provider<IReporter> provider2) {
        int i = 2 % 2;
        CustomerChannelImpl_Factory customerChannelImpl_Factory = new CustomerChannelImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return customerChannelImpl_Factory;
    }

    public static CustomerChannelImpl newInstance(CustomerCache customerCache, IReporter iReporter) {
        int i = 2 % 2;
        CustomerChannelImpl customerChannelImpl = new CustomerChannelImpl(customerCache, iReporter);
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 86 / 0;
        }
        return customerChannelImpl;
    }
}
