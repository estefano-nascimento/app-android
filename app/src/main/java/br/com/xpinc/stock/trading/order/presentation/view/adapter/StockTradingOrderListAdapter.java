package br.com.xpinc.stock.trading.order.presentation.view.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderViewHolder;", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListListener;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderViewHolder;", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemUIModel;", "", "ColorUtils", "(Ljava/util/List;)V", "(Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderListListener;", "", "IsEnabledMessageCompanion", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderListAdapter extends RecyclerView.Adapter<StockTradingOrderViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private StockTradingOrderListListener ColorUtils;
    private List<StockTradingOrderItemUIModel> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((StockTradingOrderViewHolder) viewHolder, i);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = FlutterError + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderViewHolder stockTradingOrderViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = ColorUtilsCompanion + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingOrderViewHolderColorUtilsCompanion;
        }
        throw null;
    }

    public StockTradingOrderListAdapter(StockTradingOrderListListener stockTradingOrderListListener) {
        Intrinsics.checkNotNullParameter(stockTradingOrderListListener, "");
        this.ColorUtils = stockTradingOrderListListener;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    private static StockTradingOrderViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StockTradingOrderViewHolder stockTradingOrderViewHolder = new StockTradingOrderViewHolder(new StockTradingOrderCard(context, null, 2, 0 == true ? 1 : 0));
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderViewHolder;
    }

    public final void ColorUtils(List<StockTradingOrderItemUIModel> p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.IsEnabledMessageCompanion.isEmpty()) {
            int i4 = ColorUtilsCompanion + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion.clear();
        }
        this.IsEnabledMessageCompanion.addAll(p0);
    }

    private void ColorUtilsCompanion(StockTradingOrderViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final StockTradingOrderItemUIModel stockTradingOrderItemUIModel = this.IsEnabledMessageCompanion.get(p1);
        StockTradingOrderCard stockTradingOrderCardColorUtilsCompanion = p0.ColorUtilsCompanion();
        stockTradingOrderCardColorUtilsCompanion.setStatusDate(stockTradingOrderItemUIModel.getStatusDate());
        stockTradingOrderCardColorUtilsCompanion.setStatusText(stockTradingOrderItemUIModel.getStatusDescription());
        stockTradingOrderCardColorUtilsCompanion.setStatusColor(Integer.valueOf(stockTradingOrderItemUIModel.getStatusColor()));
        stockTradingOrderCardColorUtilsCompanion.setAssetUrlImage(stockTradingOrderItemUIModel.getAssetImage());
        stockTradingOrderCardColorUtilsCompanion.setAssetSymbol(stockTradingOrderItemUIModel.getAssetSymbol());
        stockTradingOrderCardColorUtilsCompanion.setSentPrice(stockTradingOrderItemUIModel.getSentPriceText());
        stockTradingOrderCardColorUtilsCompanion.setQuantity(stockTradingOrderItemUIModel.getSentExecutedQuantity());
        stockTradingOrderCardColorUtilsCompanion.setSideType(stockTradingOrderItemUIModel.getSideType());
        stockTradingOrderCardColorUtilsCompanion.setDetailVisibility(stockTradingOrderItemUIModel.getAction().getShowDetails());
        stockTradingOrderCardColorUtilsCompanion.setDetailAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderListAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderListAdapter stockTradingOrderListAdapter = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return StockTradingOrderListAdapter.ColorUtils(stockTradingOrderListAdapter, stockTradingOrderItemUIModel);
                }
                int i5 = 29 / 0;
                return StockTradingOrderListAdapter.ColorUtils(stockTradingOrderListAdapter, stockTradingOrderItemUIModel);
            }
        });
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(StockTradingOrderListAdapter stockTradingOrderListAdapter, StockTradingOrderItemUIModel stockTradingOrderItemUIModel) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderListAdapter, "");
            Intrinsics.checkNotNullParameter(stockTradingOrderItemUIModel, "");
            stockTradingOrderListAdapter.ColorUtils.ColorUtils(stockTradingOrderItemUIModel);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderListAdapter, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderItemUIModel, "");
        stockTradingOrderListAdapter.ColorUtils.ColorUtils(stockTradingOrderItemUIModel);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 28 / 0;
        }
        return unit2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = this.IsEnabledMessageCompanion.size();
        int i3 = ColorUtilsCompanion + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderListAdapter stockTradingOrderListAdapter, StockTradingOrderItemUIModel stockTradingOrderItemUIModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(stockTradingOrderListAdapter, stockTradingOrderItemUIModel);
        }
        FlutterError(stockTradingOrderListAdapter, stockTradingOrderItemUIModel);
        throw null;
    }
}
