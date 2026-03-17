package br.com.xpinc.stock.trading.stoptrading.data;

import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopType;
import io.reactivex.Single;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0083\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;", "", "", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "p1", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "p2", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p3", "", "p4", "Ljava/util/Date;", "p5", "p6", "p7", "p8", "p9", "p10", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "p11", "", "p12", "Lio/reactivex/Single;", "FlutterError", "(DLbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;DDLbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;Z)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingStopTradeRepository {
    Single<String> FlutterError(double p0, TradeModule p1, OrderTimeInForce p2, Side p3, String p4, Date p5, String p6, Double p7, Double p8, double p9, double p10, StockTradingStopType p11, boolean p12);
}
