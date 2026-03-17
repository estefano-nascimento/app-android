package br.com.xpinc.stock.widget.xpviewcomponents.touchhelper;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/touchhelper/SimpleItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/touchhelper/ItemTouchHelperListener;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/touchhelper/ItemTouchHelperListener;Z)V", "FlutterError", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "IsEnabledMessage", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "p2", "ColorUtilsCompanion", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/touchhelper/ItemTouchHelperListener;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleItemTouchHelperCallback extends ItemTouchHelper.Callback {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;
    private final ItemTouchHelperListener IsEnabledMessageCompanion;

    private SimpleItemTouchHelperCallback(ItemTouchHelperListener itemTouchHelperListener, boolean z) {
        Intrinsics.checkNotNullParameter(itemTouchHelperListener, "");
        this.IsEnabledMessageCompanion = itemTouchHelperListener;
        this.ColorUtilsCompanion = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimpleItemTouchHelperCallback(ItemTouchHelperListener itemTouchHelperListener, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            z = i2 % 2 == 0;
            int i3 = 2 % 2;
        }
        this(itemTouchHelperListener, z);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int IsEnabledMessage(RecyclerView p0, RecyclerView.ViewHolder p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean z = p0.getLayoutManager() instanceof GridLayoutManager;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!(p0.getLayoutManager() instanceof GridLayoutManager)) {
            return 196611;
        }
        int i3 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return 983055;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean ColorUtilsCompanion(RecyclerView p0, RecyclerView.ViewHolder p1, RecyclerView.ViewHolder p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1.getItemViewType() == p2.getItemViewType() || !(!this.ColorUtilsCompanion)) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p1.getAdapterPosition(), p2.getAdapterPosition());
            return true;
        }
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewHolder, "");
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }
}
