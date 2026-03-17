package br.com.xpinc.stock.home.di;

import br.com.xpinc.stock.home.data.HomeService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeModule_ProvideServiceFactory implements Factory<HomeService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        HomeService homeServiceColorUtils = ColorUtils();
        int i3 = FlutterError + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
        return homeServiceColorUtils;
    }

    private HomeModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private HomeService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
            throw null;
        }
        HomeService homeServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i3 = FlutterError + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return homeServiceColorUtilsCompanion;
    }

    public static HomeModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        HomeModule_ProvideServiceFactory homeModule_ProvideServiceFactory = new HomeModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return homeModule_ProvideServiceFactory;
    }

    private static HomeService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        HomeService homeService = (HomeService) Preconditions.IsEnabledMessage(HomeModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return homeService;
    }
}
