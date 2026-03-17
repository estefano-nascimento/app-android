package br.com.xpinc.stock.trading.termtrading.domain.model;

import br.com.xpinc.stock.trading.termtrading.data.model.StockTradingTermTradeListResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/model/StockTradingTermTradeListResponse;", "Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/termtrading/data/model/StockTradingTermTradeListResponse;)Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final StockTradingTermTrade IsEnabledMessageCompanion(StockTradingTermTradeListResponse stockTradingTermTradeListResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeListResponse, "");
        StockTradingTermTrade stockTradingTermTrade = new StockTradingTermTrade(stockTradingTermTradeListResponse.getFunderConditionId(), stockTradingTermTradeListResponse.getDueDate(), stockTradingTermTradeListResponse.getTax(), stockTradingTermTradeListResponse.getPrice(), stockTradingTermTradeListResponse.getVolume(), stockTradingTermTradeListResponse.getVolumeCurrency());
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingTermTrade;
        }
        throw null;
    }
}
