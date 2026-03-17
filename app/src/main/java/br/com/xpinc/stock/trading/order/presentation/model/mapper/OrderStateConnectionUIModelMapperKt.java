package br.com.xpinc.stock.trading.order.presentation.model.mapper;

import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderStateConnection;
import br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;)Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OrderStateConnectionUIModelMapperKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final OrderStateConnectionUIModel ColorUtilsCompanion(StockTradingOrderStateConnection stockTradingOrderStateConnection) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderStateConnection, "");
        Object obj = null;
        if (stockTradingOrderStateConnection instanceof StockTradingOrderStateConnection.Connected) {
            int i4 = ColorUtils + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return OrderStateConnectionUIModel.Connected.INSTANCE;
            }
            OrderStateConnectionUIModel.Connected connected = OrderStateConnectionUIModel.Connected.INSTANCE;
            throw null;
        }
        if (stockTradingOrderStateConnection instanceof StockTradingOrderStateConnection.UpdateOrder) {
            OrderStateConnectionUIModel.UpdateOrder updateOrder = new OrderStateConnectionUIModel.UpdateOrder(StockTradingOrderUIModelMapperKt.ColorUtils(((StockTradingOrderStateConnection.UpdateOrder) stockTradingOrderStateConnection).getOrder()));
            int i5 = ColorUtils + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return updateOrder;
        }
        if (stockTradingOrderStateConnection instanceof StockTradingOrderStateConnection.UpdatePush) {
            return new OrderStateConnectionUIModel.UpdatePush(StockTradingOrderUIModelMapperKt.IsEnabledMessage(((StockTradingOrderStateConnection.UpdatePush) stockTradingOrderStateConnection).getPush()));
        }
        if (Intrinsics.areEqual(stockTradingOrderStateConnection, StockTradingOrderStateConnection.Reset.INSTANCE)) {
            return OrderStateConnectionUIModel.ResetConnection.INSTANCE;
        }
        if (!Intrinsics.areEqual(stockTradingOrderStateConnection, StockTradingOrderStateConnection.Unauthorized.INSTANCE)) {
            if (!Intrinsics.areEqual(stockTradingOrderStateConnection, StockTradingOrderStateConnection.NoConnection.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i7 = ColorUtils + 69;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return OrderStateConnectionUIModel.NoConnection.INSTANCE;
        }
        int i9 = ColorUtils + 35;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return OrderStateConnectionUIModel.Unauthorized.INSTANCE;
        }
        OrderStateConnectionUIModel.Unauthorized unauthorized = OrderStateConnectionUIModel.Unauthorized.INSTANCE;
        obj.hashCode();
        throw null;
    }
}
