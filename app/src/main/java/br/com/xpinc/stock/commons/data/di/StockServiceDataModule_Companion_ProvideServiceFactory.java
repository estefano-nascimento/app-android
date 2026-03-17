package br.com.xpinc.stock.commons.data.di;

import br.com.xpinc.stock.commons.data.di.StockServiceDataModule;
import br.com.xpinc.stock.commons.data.services.ServicesService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockServiceDataModule_Companion_ProvideServiceFactory implements Factory<ServicesService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final StockServiceDataModule.Companion module;
    private final Provider<Retrofit> retrofitProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            get();
            throw null;
        }
        ServicesService servicesService = get();
        int i3 = FlutterError + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return servicesService;
    }

    public StockServiceDataModule_Companion_ProvideServiceFactory(StockServiceDataModule.Companion companion, Provider<Retrofit> provider) {
        this.module = companion;
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider
    public final ServicesService get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return provideService(this.module, this.retrofitProvider.get());
        }
        int i3 = 98 / 0;
        return provideService(this.module, this.retrofitProvider.get());
    }

    public static StockServiceDataModule_Companion_ProvideServiceFactory create(StockServiceDataModule.Companion companion, Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockServiceDataModule_Companion_ProvideServiceFactory stockServiceDataModule_Companion_ProvideServiceFactory = new StockServiceDataModule_Companion_ProvideServiceFactory(companion, provider);
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockServiceDataModule_Companion_ProvideServiceFactory;
    }

    public static ServicesService provideService(StockServiceDataModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ServicesService servicesService = (ServicesService) Preconditions.IsEnabledMessage(companion.provideService(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return servicesService;
    }
}
