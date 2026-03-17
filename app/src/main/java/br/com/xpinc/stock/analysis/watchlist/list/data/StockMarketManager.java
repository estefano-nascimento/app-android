package br.com.xpinc.stock.analysis.watchlist.list.data;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u0007\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;", "", "", "", "p0", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "()Lio/reactivex/Observable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockMarketManager {
    Flowable<List<Quote>> ColorUtilsCompanion(List<String> p0);

    Observable<StockExchangeConnectionState> ColorUtilsCompanion();

    Completable FlutterError();
}
