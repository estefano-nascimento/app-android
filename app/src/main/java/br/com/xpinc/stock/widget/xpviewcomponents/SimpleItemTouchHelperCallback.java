package br.com.xpinc.stock.widget.xpviewcomponents;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/SimpleItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/ItemTouchHelperListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/ItemTouchHelperListener;)V", "", "FlutterError", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "p1", "", "IsEnabledMessage", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "p2", "ColorUtilsCompanion", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/ItemTouchHelperListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleItemTouchHelperCallback extends ItemTouchHelper.Callback {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ItemTouchHelperListener FlutterError;

    public SimpleItemTouchHelperCallback(ItemTouchHelperListener itemTouchHelperListener) {
        Intrinsics.checkNotNullParameter(itemTouchHelperListener, "");
        this.FlutterError = itemTouchHelperListener;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int IsEnabledMessage(RecyclerView p0, RecyclerView.ViewHolder p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!(p0.getLayoutManager() instanceof GridLayoutManager)) {
            int i2 = ColorUtils + 79;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 196611;
        }
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return 983055;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean ColorUtilsCompanion(RecyclerView p0, RecyclerView.ViewHolder p1, RecyclerView.ViewHolder p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            p1.getItemViewType();
            p2.getItemViewType();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1.getItemViewType() == p2.getItemViewType()) {
            this.FlutterError.IsEnabledMessage(p1.getAdapterPosition(), p2.getAdapterPosition());
            return true;
        }
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtils = i3 % 128;
        return i3 % 2 == 0;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewHolder, "");
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }
}
