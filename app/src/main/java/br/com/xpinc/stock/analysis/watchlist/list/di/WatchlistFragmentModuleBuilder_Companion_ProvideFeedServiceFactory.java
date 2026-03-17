package br.com.xpinc.stock.analysis.watchlist.list.di;

import br.com.xpinc.stock.analysis.watchlist.list.data.service.WatchlistService;
import br.com.xpinc.stock.analysis.watchlist.list.di.WatchlistFragmentModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistFragmentModuleBuilder_Companion_ProvideFeedServiceFactory implements Factory<WatchlistService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;
    private final WatchlistFragmentModuleBuilder.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return watchlistServiceIsEnabledMessageCompanion;
    }

    private WatchlistService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistServiceFlutterError = FlutterError(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistServiceFlutterError;
        }
        throw null;
    }

    private static WatchlistService FlutterError(WatchlistFragmentModuleBuilder.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistService = (WatchlistService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return watchlistService;
    }
}
