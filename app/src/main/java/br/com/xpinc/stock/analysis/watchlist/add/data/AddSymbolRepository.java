package br.com.xpinc.stock.analysis.watchlist.add.data;

import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;", "", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "Lio/reactivex/Single;", "", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AddSymbolRepository {
    Single<Boolean> FlutterError(List<QuoteSearchItem> p0);
}
