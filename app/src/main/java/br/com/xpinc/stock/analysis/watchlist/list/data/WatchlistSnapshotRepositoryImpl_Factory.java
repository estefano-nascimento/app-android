package br.com.xpinc.stock.analysis.watchlist.list.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistSnapshotRepositoryImpl_Factory implements Factory<WatchlistSnapshotRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ExchangeSecurityListService> ColorUtils;
    private final Provider<ExchangeQuoteService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WatchlistSnapshotRepositoryImpl FlutterError() {
        int i = 2 % 2;
        WatchlistSnapshotRepositoryImpl watchlistSnapshotRepositoryImpl = new WatchlistSnapshotRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistSnapshotRepositoryImpl;
    }
}
