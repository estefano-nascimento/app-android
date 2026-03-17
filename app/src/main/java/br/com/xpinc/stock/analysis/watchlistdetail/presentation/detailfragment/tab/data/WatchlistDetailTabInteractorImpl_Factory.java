package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailTabInteractorImpl_Factory implements Factory<WatchlistDetailTabInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<BehaviorSubject<InsightContent>> ColorUtils;
    private final Provider<ExchangeQuoteDataSource> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailTabInteractorImpl watchlistDetailTabInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistDetailTabInteractorImplColorUtilsCompanion;
    }

    private WatchlistDetailTabInteractorImpl_Factory(Provider<BehaviorSubject<InsightContent>> provider, Provider<ExchangeQuoteDataSource> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private WatchlistDetailTabInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        WatchlistDetailTabInteractorImpl watchlistDetailTabInteractorImpl = new WatchlistDetailTabInteractorImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailTabInteractorImpl;
    }

    public static WatchlistDetailTabInteractorImpl_Factory ColorUtils(Provider<BehaviorSubject<InsightContent>> provider, Provider<ExchangeQuoteDataSource> provider2) {
        int i = 2 % 2;
        WatchlistDetailTabInteractorImpl_Factory watchlistDetailTabInteractorImpl_Factory = new WatchlistDetailTabInteractorImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailTabInteractorImpl_Factory;
    }
}
