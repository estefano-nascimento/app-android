package br.com.xpinc.stock.commons.data.di;

import br.com.xpinc.stock.commons.data.services.ServicesService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class StockServiceDataModule_ProvideServiceFactory implements Factory<ServicesService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> retrofitProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesService servicesService = get();
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return servicesService;
    }

    public StockServiceDataModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider
    public final ServicesService get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            provideService(this.retrofitProvider.get());
            throw null;
        }
        ServicesService servicesServiceProvideService = provideService(this.retrofitProvider.get());
        int i3 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return servicesServiceProvideService;
    }

    public static StockServiceDataModule_ProvideServiceFactory create(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockServiceDataModule_ProvideServiceFactory stockServiceDataModule_ProvideServiceFactory = new StockServiceDataModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockServiceDataModule_ProvideServiceFactory;
    }

    public static ServicesService provideService(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesService servicesService = (ServicesService) Preconditions.IsEnabledMessage(StockServiceDataModule.provideService(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return servicesService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
