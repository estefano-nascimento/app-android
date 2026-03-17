package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicOffshoreItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicOffshoreItemView;", "item", "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicOffshoreItemView;)V", "Lbr/com/xp/dynamic/component/XPDynamicOffshoreItemView;", "getItem", "()Lbr/com/xp/dynamic/component/XPDynamicOffshoreItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OffshoreItemViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final XPDynamicOffshoreItemView item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffshoreItemViewHolder(XPDynamicOffshoreItemView xPDynamicOffshoreItemView) {
        super(xPDynamicOffshoreItemView);
        Intrinsics.checkNotNullParameter(xPDynamicOffshoreItemView, "");
        this.item = xPDynamicOffshoreItemView;
    }

    public final XPDynamicOffshoreItemView getItem() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        XPDynamicOffshoreItemView xPDynamicOffshoreItemView = this.item;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDynamicOffshoreItemView;
        }
        throw null;
    }
}
