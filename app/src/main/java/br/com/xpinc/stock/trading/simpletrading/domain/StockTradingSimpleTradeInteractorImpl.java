package br.com.xpinc.stock.trading.simpletrading.domain;

import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepository;
import io.reactivex.Single;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractor;", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;)V", "", "", "p1", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "p2", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "p3", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p4", "Ljava/util/Date;", "p5", "p6", "p7", "Lio/reactivex/Single;", "IsEnabledMessage", "(Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/util/Date;DLjava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSimpleTradeInteractorImpl implements StockTradingSimpleTradeInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final StockTradingSimpleTradeRepository ColorUtils;

    @Inject
    public StockTradingSimpleTradeInteractorImpl(StockTradingSimpleTradeRepository stockTradingSimpleTradeRepository) {
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeRepository, "");
        this.ColorUtils = stockTradingSimpleTradeRepository;
    }

    @Override // br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeInteractor
    public final Single<String> IsEnabledMessage(String p0, double p1, TradeModule p2, OrderTimeInForce p3, Side p4, Date p5, double p6, String p7) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p7, "");
        Single<String> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(p0, p1, p2, p3, p4, p5, p6, p7);
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }
}
