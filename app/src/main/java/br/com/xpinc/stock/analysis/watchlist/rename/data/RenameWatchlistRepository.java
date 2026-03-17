package br.com.xpinc.stock.analysis.watchlist.rename.data;

import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;", "", "", "p0", "p1", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RenameWatchlistRepository {
    Single<Pair<Boolean, Watchlist>> FlutterError(String p0, String p1);
}
