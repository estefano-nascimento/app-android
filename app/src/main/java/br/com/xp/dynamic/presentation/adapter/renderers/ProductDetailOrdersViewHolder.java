package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductDetailOrders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailOrdersViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicProductDetailOrders;", "item", "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicProductDetailOrders;)V", "Lbr/com/xp/dynamic/component/XPDynamicProductDetailOrders;", "getItem", "()Lbr/com/xp/dynamic/component/XPDynamicProductDetailOrders;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDetailOrdersViewHolder extends RecyclerView.ViewHolder {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XPDynamicProductDetailOrders item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailOrdersViewHolder(XPDynamicProductDetailOrders xPDynamicProductDetailOrders) {
        super(xPDynamicProductDetailOrders);
        Intrinsics.checkNotNullParameter(xPDynamicProductDetailOrders, "");
        this.item = xPDynamicProductDetailOrders;
    }

    public final XPDynamicProductDetailOrders getItem() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPDynamicProductDetailOrders xPDynamicProductDetailOrders = this.item;
        int i4 = i2 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPDynamicProductDetailOrders;
    }
}
