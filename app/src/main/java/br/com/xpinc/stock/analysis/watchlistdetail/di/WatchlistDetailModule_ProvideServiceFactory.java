package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.stock.analysis.watchlistdetail.data.service.WatchlistDetailService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailModule_ProvideServiceFactory implements Factory<WatchlistDetailService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WatchlistDetailModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private WatchlistDetailService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.FlutterError.get());
        }
        int i3 = 86 / 0;
        return FlutterError(this.FlutterError.get());
    }

    public static WatchlistDetailModule_ProvideServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        WatchlistDetailModule_ProvideServiceFactory watchlistDetailModule_ProvideServiceFactory = new WatchlistDetailModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailModule_ProvideServiceFactory;
    }

    private static WatchlistDetailService FlutterError(Retrofit retrofit) {
        WatchlistDetailService watchlistDetailService;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WatchlistDetailModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            watchlistDetailService = (WatchlistDetailService) objIsEnabledMessage;
            int i4 = 53 / 0;
        } else {
            watchlistDetailService = (WatchlistDetailService) objIsEnabledMessage;
        }
        int i5 = ColorUtils + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return watchlistDetailService;
    }
}
