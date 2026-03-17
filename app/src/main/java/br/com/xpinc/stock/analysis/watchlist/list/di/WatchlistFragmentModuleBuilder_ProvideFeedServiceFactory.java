package br.com.xpinc.stock.analysis.watchlist.list.di;

import br.com.xpinc.stock.analysis.watchlist.list.data.service.WatchlistService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class WatchlistFragmentModuleBuilder_ProvideFeedServiceFactory implements Factory<WatchlistService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return watchlistServiceIsEnabledMessageCompanion;
    }

    private WatchlistFragmentModuleBuilder_ProvideFeedServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private WatchlistService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistServiceColorUtils = ColorUtils(this.ColorUtils.get());
        int i4 = FlutterError + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WatchlistFragmentModuleBuilder_ProvideFeedServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        WatchlistFragmentModuleBuilder_ProvideFeedServiceFactory watchlistFragmentModuleBuilder_ProvideFeedServiceFactory = new WatchlistFragmentModuleBuilder_ProvideFeedServiceFactory(provider);
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return watchlistFragmentModuleBuilder_ProvideFeedServiceFactory;
    }

    private static WatchlistService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistService = (WatchlistService) Preconditions.IsEnabledMessage(WatchlistFragmentModuleBuilder.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return watchlistService;
    }
}
