package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class StockAnalysisWatchlistCreateInteractorImpl_Factory implements Factory<StockAnalysisWatchlistCreateInteractorImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<AuthRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockAnalysisWatchlistCreateInteractorImpl_Factory(Provider<RemoteConfigRepository> provider, Provider<AuthRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
    }

    private StockAnalysisWatchlistCreateInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateInteractorImpl stockAnalysisWatchlistCreateInteractorImpl = new StockAnalysisWatchlistCreateInteractorImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistCreateInteractorImpl;
    }

    public static StockAnalysisWatchlistCreateInteractorImpl_Factory FlutterError(Provider<RemoteConfigRepository> provider, Provider<AuthRepository> provider2) {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateInteractorImpl_Factory stockAnalysisWatchlistCreateInteractorImpl_Factory = new StockAnalysisWatchlistCreateInteractorImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistCreateInteractorImpl_Factory;
    }
}
