package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleHorizontalItemVO;
import br.com.xp.push.R;
import br.com.xp.shared.extensions.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderKeyValueAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderKeyValueAdapter$OrderKeyValueViewHolder;", "", "Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderKeyValueAdapter$OrderKeyValueViewHolder;", "getItemCount", "()I", "", "ColorUtils", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderKeyValueAdapter$OrderKeyValueViewHolder;I)V", "IsEnabledMessageCompanion", "Ljava/util/List;", "OrderKeyValueViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderKeyValueAdapter extends RecyclerView.Adapter<OrderKeyValueViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<SimpleHorizontalItemVO> IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((OrderKeyValueViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        OrderKeyValueViewHolder orderKeyValueViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            return orderKeyValueViewHolderIsEnabledMessage;
        }
        throw null;
    }

    public OrderKeyValueAdapter(List<SimpleHorizontalItemVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
    }

    private OrderKeyValueViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OrderKeyValueViewHolder orderKeyValueViewHolder = new OrderKeyValueViewHolder(this, ContextExtensionKt.FlutterError(context, R.layout._CREATION, viewGroup, false));
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return orderKeyValueViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        throw null;
    }

    private void ColorUtils(OrderKeyValueViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessage(this.IsEnabledMessage.get(p1));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessage(this.IsEnabledMessage.get(p1));
        int i3 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderKeyValueAdapter$OrderKeyValueViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/adapter/OrderKeyValueAdapter;Landroid/view/View;)V", "Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", "", "IsEnabledMessage", "(Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class OrderKeyValueViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        final /* synthetic */ OrderKeyValueAdapter ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderKeyValueViewHolder(OrderKeyValueAdapter orderKeyValueAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtils = orderKeyValueAdapter;
        }

        public final void IsEnabledMessage(SimpleHorizontalItemVO p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ((TextView) this.itemView.findViewById(R.id.INotificationSideChannel_Parcel)).setText(p0.getLabel());
            ((TextView) this.itemView.findViewById(R.id.INotificationSideChannelStubProxy)).setText(p0.getValue());
            int i4 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }
}
