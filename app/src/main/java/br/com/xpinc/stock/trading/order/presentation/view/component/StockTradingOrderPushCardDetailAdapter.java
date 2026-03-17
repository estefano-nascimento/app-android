package br.com.xpinc.stock.trading.order.presentation.view.component;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderPushCardDetailItemBinding;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDetailUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000b\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCardDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCardDetailAdapter$StockTradingOrderPushDetailViewHolder;", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCardDetailAdapter$StockTradingOrderPushDetailViewHolder;", "", "(Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCardDetailAdapter$StockTradingOrderPushDetailViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "FlutterError", "StockTradingOrderPushDetailViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderPushCardDetailAdapter extends RecyclerView.Adapter<StockTradingOrderPushDetailViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<StockTradingOrderItemDetailUIModel> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((StockTradingOrderPushDetailViewHolder) viewHolder, i);
        int i5 = FlutterError + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderPushDetailViewHolder stockTradingOrderPushDetailViewHolderColorUtils = ColorUtils(viewGroup);
        if (i4 == 0) {
            int i5 = 93 / 0;
        }
        int i6 = FlutterError + 41;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return stockTradingOrderPushDetailViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public StockTradingOrderPushCardDetailAdapter(List<StockTradingOrderItemDetailUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = list;
    }

    private StockTradingOrderPushDetailViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockTradingOrderPushCardDetailItemBinding stockTradingOrderPushCardDetailItemBindingColorUtils = StockTradingOrderPushCardDetailItemBinding.ColorUtils(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(stockTradingOrderPushCardDetailItemBindingColorUtils, "");
        StockTradingOrderPushDetailViewHolder stockTradingOrderPushDetailViewHolder = new StockTradingOrderPushDetailViewHolder(this, stockTradingOrderPushCardDetailItemBindingColorUtils);
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderPushDetailViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(StockTradingOrderPushDetailViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils(this.FlutterError.get(p1));
        int i4 = IsEnabledMessageCompanion + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.size();
        }
        this.FlutterError.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCardDetailAdapter$StockTradingOrderPushDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardDetailItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCardDetailAdapter;Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardDetailItemBinding;)V", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "", "ColorUtils", "(Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;)V", "FlutterError", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardDetailItemBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class StockTradingOrderPushDetailViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final StockTradingOrderPushCardDetailItemBinding IsEnabledMessage;
        final /* synthetic */ StockTradingOrderPushCardDetailAdapter IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StockTradingOrderPushDetailViewHolder(StockTradingOrderPushCardDetailAdapter stockTradingOrderPushCardDetailAdapter, StockTradingOrderPushCardDetailItemBinding stockTradingOrderPushCardDetailItemBinding) {
            super(stockTradingOrderPushCardDetailItemBinding.IsEnabledMessage());
            Intrinsics.checkNotNullParameter(stockTradingOrderPushCardDetailItemBinding, "");
            this.IsEnabledMessage = stockTradingOrderPushCardDetailAdapter;
            this.IsEnabledMessage = stockTradingOrderPushCardDetailItemBinding;
        }

        public final void ColorUtils(StockTradingOrderItemDetailUIModel p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.ColorUtils.setText(p0.getKey());
                this.IsEnabledMessage.IsEnabledMessage.setText(p0.getValue());
                p0.isKeyBold();
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.ColorUtils.setText(p0.getKey());
            this.IsEnabledMessage.IsEnabledMessage.setText(p0.getValue());
            if (p0.isKeyBold()) {
                this.IsEnabledMessage.ColorUtils.setTypeface(null, 1);
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            } else {
                this.IsEnabledMessage.ColorUtils.setTypeface(null, 0);
            }
            if (p0.isValueBold()) {
                this.IsEnabledMessage.IsEnabledMessage.setTypeface(null, 1);
            } else {
                this.IsEnabledMessage.IsEnabledMessage.setTypeface(null, 0);
            }
        }
    }
}
