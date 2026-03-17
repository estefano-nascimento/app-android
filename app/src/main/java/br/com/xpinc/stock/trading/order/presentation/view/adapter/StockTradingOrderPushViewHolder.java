package br.com.xpinc.stock.trading.order.presentation.view.adapter;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderPushCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCard;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCard;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCard;", "FlutterError", "()Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCard;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderPushViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockTradingOrderPushCard IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderPushViewHolder(StockTradingOrderPushCard stockTradingOrderPushCard) {
        super(stockTradingOrderPushCard);
        Intrinsics.checkNotNullParameter(stockTradingOrderPushCard, "");
        this.IsEnabledMessageCompanion = stockTradingOrderPushCard;
    }

    public final StockTradingOrderPushCard FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderPushCard stockTradingOrderPushCard = this.IsEnabledMessageCompanion;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderPushCard;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
