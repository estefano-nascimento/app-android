package br.com.xpinc.stock.analysis.watchlist.list.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModelEmpty;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistModelEmpty extends WatchlistModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchlistModelEmpty(WatchlistVO watchlistVO) {
        super(watchlistVO, null);
        Intrinsics.checkNotNullParameter(watchlistVO, "");
    }
}
