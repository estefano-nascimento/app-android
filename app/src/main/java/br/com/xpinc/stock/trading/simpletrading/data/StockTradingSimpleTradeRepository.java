package br.com.xpinc.stock.trading.simpletrading.data;

import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import io.reactivex.Single;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JW\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;", "", "", "p0", "", "p1", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "p2", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "p3", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p4", "Ljava/util/Date;", "p5", "p6", "p7", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/util/Date;DLjava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingSimpleTradeRepository {
    Single<String> ColorUtilsCompanion(String p0, double p1, TradeModule p2, OrderTimeInForce p3, Side p4, Date p5, double p6, String p7);
}
