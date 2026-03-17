package br.com.xpinc.stock.analysis.watchlist.list.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\t\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "watchlistVO", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)V", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "getWatchlistVO", "()Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModelEmpty;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModelFull;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchlistModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final WatchlistVO watchlistVO;

    private WatchlistModel(WatchlistVO watchlistVO) {
        this.watchlistVO = watchlistVO;
    }

    public final WatchlistVO getWatchlistVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        WatchlistVO watchlistVO = this.watchlistVO;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return watchlistVO;
        }
        throw null;
    }

    public /* synthetic */ WatchlistModel(WatchlistVO watchlistVO, DefaultConstructorMarker defaultConstructorMarker) {
        this(watchlistVO);
    }
}
