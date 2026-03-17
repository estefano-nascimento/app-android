package br.com.xpinc.stock.commons.data.services;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class MarginLoanDeeplinkRepositoryImpl_Factory implements Factory<MarginLoanDeeplinkRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<ServicesService> serviceProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MarginLoanDeeplinkRepositoryImpl marginLoanDeeplinkRepositoryImpl = get();
        int i4 = IsEnabledMessage + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return marginLoanDeeplinkRepositoryImpl;
    }

    public MarginLoanDeeplinkRepositoryImpl_Factory(Provider<ServicesService> provider) {
        this.serviceProvider = provider;
    }

    @Override // javax.inject.Provider
    public final MarginLoanDeeplinkRepositoryImpl get() {
        int i = 2 % 2;
        MarginLoanDeeplinkRepositoryImpl marginLoanDeeplinkRepositoryImpl = new MarginLoanDeeplinkRepositoryImpl(this.serviceProvider.get());
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return marginLoanDeeplinkRepositoryImpl;
    }

    public static MarginLoanDeeplinkRepositoryImpl_Factory create(Provider<ServicesService> provider) {
        int i = 2 % 2;
        MarginLoanDeeplinkRepositoryImpl_Factory marginLoanDeeplinkRepositoryImpl_Factory = new MarginLoanDeeplinkRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return marginLoanDeeplinkRepositoryImpl_Factory;
    }

    public static MarginLoanDeeplinkRepositoryImpl newInstance(ServicesService servicesService) {
        int i = 2 % 2;
        MarginLoanDeeplinkRepositoryImpl marginLoanDeeplinkRepositoryImpl = new MarginLoanDeeplinkRepositoryImpl(servicesService);
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return marginLoanDeeplinkRepositoryImpl;
    }
}
