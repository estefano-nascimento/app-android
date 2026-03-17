package br.com.xpinc.stock.trading.order.data;

import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\t\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "ColorUtils", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderSseAuthResponse;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderRepository {
    Single<Integer> ColorUtils();

    Single<StockTradingOrder> ColorUtilsCompanion();

    Single<StockTradingOrderSseAuthResponse> IsEnabledMessage();
}
