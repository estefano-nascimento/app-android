package br.com.xpinc.stock.trading.termtrading.presentation.model;

import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;)Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeItemUIModelKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final StockTradingTermTradeItemUIModel IsEnabledMessageCompanion(StockTradingTermTrade stockTradingTermTrade) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTrade, "");
        long funderConditionId = stockTradingTermTrade.getFunderConditionId();
        String dueDate = stockTradingTermTrade.getDueDate();
        String tax = stockTradingTermTrade.getTax();
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = new StockTradingTermTradeItemUIModel(funderConditionId, dueDate, stockTradingTermTrade.getPrice(), stockTradingTermTrade.getVolumeCurrency(), tax, stockTradingTermTrade.getVolume(), false, 64, null);
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingTermTradeItemUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
