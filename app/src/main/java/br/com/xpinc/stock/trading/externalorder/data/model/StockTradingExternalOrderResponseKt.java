package br.com.xpinc.stock.trading.externalorder.data.model;

import br.com.xpinc.stock.trading.externalorder.domain.model.StockTradingExternalOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/data/model/StockTradingExternalOrderResponse;", "Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;", "FlutterError", "(Lbr/com/xpinc/stock/trading/externalorder/data/model/StockTradingExternalOrderResponse;)Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderResponseKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final StockTradingExternalOrder FlutterError(StockTradingExternalOrderResponse stockTradingExternalOrderResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderResponse, "");
        StockTradingExternalOrder stockTradingExternalOrder = new StockTradingExternalOrder(stockTradingExternalOrderResponse.getId(), stockTradingExternalOrderResponse.getUrl(), stockTradingExternalOrderResponse.getJavascript());
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrder;
    }
}
