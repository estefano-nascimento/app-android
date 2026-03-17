package br.com.xpinc.stock.analysis.watchlist.ordination.di;

import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistOrdinationModule_ProvideServiceFactory implements Factory<WatchlistOrdinationService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistOrdinationService watchlistOrdinationServiceColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return watchlistOrdinationServiceColorUtils;
    }

    private WatchlistOrdinationModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private WatchlistOrdinationService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistOrdinationService watchlistOrdinationServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError.get());
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return watchlistOrdinationServiceIsEnabledMessage;
    }

    public static WatchlistOrdinationModule_ProvideServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        WatchlistOrdinationModule_ProvideServiceFactory watchlistOrdinationModule_ProvideServiceFactory = new WatchlistOrdinationModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return watchlistOrdinationModule_ProvideServiceFactory;
    }

    private static WatchlistOrdinationService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WatchlistOrdinationModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WatchlistOrdinationService watchlistOrdinationService = (WatchlistOrdinationService) objIsEnabledMessage;
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return watchlistOrdinationService;
    }
}
