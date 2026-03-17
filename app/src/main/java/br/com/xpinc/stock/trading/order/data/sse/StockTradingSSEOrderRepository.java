package br.com.xpinc.stock.trading.order.data.sse;

import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderStateConnection;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;", "", "", "p0", "p1", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingSSEOrderRepository {
    Completable ColorUtils();

    Flowable<StockTradingOrderStateConnection> ColorUtilsCompanion(String p0, String p1);
}
