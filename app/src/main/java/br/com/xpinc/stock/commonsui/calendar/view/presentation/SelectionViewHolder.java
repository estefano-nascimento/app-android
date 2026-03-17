package br.com.xpinc.stock.commonsui.calendar.view.presentation;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.databinding.ItemFastSelectionBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/SelectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/commonsui/databinding/ItemFastSelectionBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/commonsui/databinding/ItemFastSelectionBinding;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commonsui/databinding/ItemFastSelectionBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/commonsui/databinding/ItemFastSelectionBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectionViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ItemFastSelectionBinding FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionViewHolder(ItemFastSelectionBinding itemFastSelectionBinding) {
        super(itemFastSelectionBinding.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullParameter(itemFastSelectionBinding, "");
        this.FlutterError = itemFastSelectionBinding;
    }

    public final ItemFastSelectionBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ItemFastSelectionBinding itemFastSelectionBinding = this.FlutterError;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return itemFastSelectionBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
