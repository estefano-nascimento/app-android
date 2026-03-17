package br.com.xpinc.stock.analysis.watchlist.list.domain;

import android.content.res.Resources;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManager;
import br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeWatchlistRepository;
import dagger.internal.Factory;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class WatchlistInteractorImp_Factory implements Factory<WatchlistInteractorImp> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<ExchangeQuoteDataSource> ColorUtils;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<Locale> FlutterError;
    private final Provider<ExchangeWatchlistRepository> IsEnabledMessage;
    private final Provider<AuthRepository> IsEnabledMessageCompanion;
    private final Provider<StockMarketManager> ToggleMessage;
    private final Provider<Resources> WakelockPlusApi;
    private final Provider<WatchlistRepository> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WatchlistInteractorImp watchlistInteractorImpFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistInteractorImpFlutterError;
        }
        throw null;
    }

    private WatchlistInteractorImp_Factory(Provider<WatchlistRepository> provider, Provider<StockMarketManager> provider2, Provider<AuthRepository> provider3, Provider<RemoteConfigRepository> provider4, Provider<ExchangeQuoteDataSource> provider5, Provider<Locale> provider6, Provider<ExchangeWatchlistRepository> provider7, Provider<Resources> provider8) {
        this.WakelockPlusApiCompanion = provider;
        this.ToggleMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtilsCompanion = provider4;
        this.ColorUtils = provider5;
        this.FlutterError = provider6;
        this.IsEnabledMessage = provider7;
        this.WakelockPlusApi = provider8;
    }

    private WatchlistInteractorImp FlutterError() {
        int i = 2 % 2;
        WatchlistInteractorImp watchlistInteractorImp = new WatchlistInteractorImp(this.WakelockPlusApiCompanion.get(), this.ToggleMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.WakelockPlusApi.get());
        int i2 = ToggleMessageCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return watchlistInteractorImp;
    }

    public static WatchlistInteractorImp_Factory IsEnabledMessage(Provider<WatchlistRepository> provider, Provider<StockMarketManager> provider2, Provider<AuthRepository> provider3, Provider<RemoteConfigRepository> provider4, Provider<ExchangeQuoteDataSource> provider5, Provider<Locale> provider6, Provider<ExchangeWatchlistRepository> provider7, Provider<Resources> provider8) {
        int i = 2 % 2;
        WatchlistInteractorImp_Factory watchlistInteractorImp_Factory = new WatchlistInteractorImp_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistInteractorImp_Factory;
    }
}
