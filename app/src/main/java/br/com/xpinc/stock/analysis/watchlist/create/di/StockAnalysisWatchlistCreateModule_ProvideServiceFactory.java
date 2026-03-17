package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class StockAnalysisWatchlistCreateModule_ProvideServiceFactory implements Factory<StockAnalysisWatchlistCreateService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockAnalysisWatchlistCreateServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockAnalysisWatchlistCreateModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockAnalysisWatchlistCreateService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockAnalysisWatchlistCreateServiceIsEnabledMessageCompanion;
    }

    public static StockAnalysisWatchlistCreateModule_ProvideServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateModule_ProvideServiceFactory stockAnalysisWatchlistCreateModule_ProvideServiceFactory = new StockAnalysisWatchlistCreateModule_ProvideServiceFactory(provider);
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockAnalysisWatchlistCreateModule_ProvideServiceFactory;
        }
        throw null;
    }

    private static StockAnalysisWatchlistCreateService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateService = (StockAnalysisWatchlistCreateService) Preconditions.IsEnabledMessage(StockAnalysisWatchlistCreateModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return stockAnalysisWatchlistCreateService;
    }
}
