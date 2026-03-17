package br.com.xpinc.stock.analysis.watchlist.create.data;

import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J?\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;", "", "", "p0", "p1", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p2", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CreateWatchlistRepository {
    Single<Pair<Boolean, Watchlist>> ColorUtils(String p0, String p1, List<QuoteSearchItem> p2);
}
