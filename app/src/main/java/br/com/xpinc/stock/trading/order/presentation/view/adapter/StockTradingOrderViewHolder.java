package br.com.xpinc.stock.trading.order.presentation.view.adapter;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderCard;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderCard;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderCard;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderCard;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StockTradingOrderCard FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderViewHolder(StockTradingOrderCard stockTradingOrderCard) {
        super(stockTradingOrderCard);
        Intrinsics.checkNotNullParameter(stockTradingOrderCard, "");
        this.FlutterError = stockTradingOrderCard;
    }

    public final StockTradingOrderCard ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderCard stockTradingOrderCard = this.FlutterError;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderCard;
    }
}
