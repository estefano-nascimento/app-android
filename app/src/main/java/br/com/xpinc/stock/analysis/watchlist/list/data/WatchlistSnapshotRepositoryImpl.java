package br.com.xpinc.stock.analysis.watchlist.list.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistSnapshotRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistSnapshotRepository;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "p1", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "IsEnabledMessage", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistSnapshotRepositoryImpl implements WatchlistSnapshotRepository {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ExchangeQuoteService FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeSecurityListService IsEnabledMessage;

    @Inject
    public WatchlistSnapshotRepositoryImpl(ExchangeSecurityListService exchangeSecurityListService, ExchangeQuoteService exchangeQuoteService) {
        Intrinsics.checkNotNullParameter(exchangeSecurityListService, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteService, "");
        this.IsEnabledMessage = exchangeSecurityListService;
        this.FlutterError = exchangeQuoteService;
    }
}
