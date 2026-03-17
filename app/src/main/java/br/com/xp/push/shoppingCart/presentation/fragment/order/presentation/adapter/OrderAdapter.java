package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.OrderVO;
import br.com.xp.push.R;
import br.com.xp.shared.extensions.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderAdapter$OrderViewHolder;", "", "Lbr/com/xp/dynamic/data/model/OrderVO;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderAdapter$OrderViewHolder;", "getItemCount", "()I", "", "ColorUtilsCompanion", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderAdapter$OrderViewHolder;I)V", "Ljava/util/List;", "IsEnabledMessageCompanion", "OrderViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderAdapter extends RecyclerView.Adapter<OrderViewHolder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<OrderVO> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((OrderViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 7 / 0;
        }
        int i6 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        OrderViewHolder orderViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return orderViewHolderFlutterError;
        }
        throw null;
    }

    public OrderAdapter(List<OrderVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessageCompanion = list;
    }

    private OrderViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OrderViewHolder orderViewHolder = new OrderViewHolder(this, ContextExtensionKt.FlutterError(context, R.layout.ICustomTabsServiceDefault, viewGroup, false));
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
        return orderViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            size = this.IsEnabledMessageCompanion.size();
            int i3 = 47 / 0;
        } else {
            size = this.IsEnabledMessageCompanion.size();
        }
        int i4 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    private void ColorUtilsCompanion(OrderViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtilsCompanion(this.IsEnabledMessageCompanion.get(p1));
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderAdapter$OrderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderAdapter;Landroid/view/View;)V", "Lbr/com/xp/dynamic/data/model/OrderVO;", "", "ColorUtilsCompanion", "(Lbr/com/xp/dynamic/data/model/OrderVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class OrderViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        final /* synthetic */ OrderAdapter ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderViewHolder(OrderAdapter orderAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtils = orderAdapter;
        }

        public final void ColorUtilsCompanion(OrderVO p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ((TextView) this.itemView.findViewById(R.id.INotificationSideChannelStub)).setText(p0.getSummaryTitle());
            ((RecyclerView) this.itemView.findViewById(R.id.IEngagementSignalsCallbackDefault)).setAdapter(new OrderKeyValueAdapter(p0.getAdditionalData()));
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
