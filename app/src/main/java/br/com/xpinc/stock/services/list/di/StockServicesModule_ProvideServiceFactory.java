package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.stock.services.list.data.NewServicesTabService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockServicesModule_ProvideServiceFactory implements Factory<NewServicesTabService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockServicesModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private NewServicesTabService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.FlutterError.get());
        }
        FlutterError(this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockServicesModule_ProvideServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockServicesModule_ProvideServiceFactory stockServicesModule_ProvideServiceFactory = new StockServicesModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockServicesModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static NewServicesTabService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabService = (NewServicesTabService) Preconditions.IsEnabledMessage(StockServicesModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabService;
    }
}
