package br.com.xpinc.stock.analysis.watchlist.ordination.di;

import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationService;
import br.com.xpinc.stock.analysis.watchlist.ordination.di.WatchlistOrdinationModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistOrdinationModule_Companion_ProvideServiceFactory implements Factory<WatchlistOrdinationService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final WatchlistOrdinationModule.Companion IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistOrdinationService watchlistOrdinationServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return watchlistOrdinationServiceIsEnabledMessage;
    }

    private WatchlistOrdinationService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static WatchlistOrdinationService FlutterError(WatchlistOrdinationModule.Companion companion, Retrofit retrofit) {
        WatchlistOrdinationService watchlistOrdinationService;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            watchlistOrdinationService = (WatchlistOrdinationService) objIsEnabledMessage;
            int i4 = 42 / 0;
        } else {
            watchlistOrdinationService = (WatchlistOrdinationService) objIsEnabledMessage;
        }
        int i5 = FlutterError + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return watchlistOrdinationService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
