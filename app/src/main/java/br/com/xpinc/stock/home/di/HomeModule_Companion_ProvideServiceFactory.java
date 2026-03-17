package br.com.xpinc.stock.home.di;

import br.com.xpinc.stock.home.data.HomeService;
import br.com.xpinc.stock.home.di.HomeModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeModule_Companion_ProvideServiceFactory implements Factory<HomeService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final HomeModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        HomeService homeServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return homeServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HomeService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        HomeService homeServiceFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return homeServiceFlutterError;
    }

    private static HomeService FlutterError(HomeModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        HomeService homeService = (HomeService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return homeService;
        }
        throw null;
    }
}
