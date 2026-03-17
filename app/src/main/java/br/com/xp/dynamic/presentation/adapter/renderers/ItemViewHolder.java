package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicItemView;", "item", "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicItemView;)V", "Lbr/com/xp/dynamic/component/XPDynamicItemView;", "getItem", "()Lbr/com/xp/dynamic/component/XPDynamicItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final XPDynamicItemView item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemViewHolder(XPDynamicItemView xPDynamicItemView) {
        super(xPDynamicItemView);
        Intrinsics.checkNotNullParameter(xPDynamicItemView, "");
        this.item = xPDynamicItemView;
    }

    public final XPDynamicItemView getItem() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        XPDynamicItemView xPDynamicItemView = this.item;
        int i4 = i2 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDynamicItemView;
        }
        throw null;
    }
}
