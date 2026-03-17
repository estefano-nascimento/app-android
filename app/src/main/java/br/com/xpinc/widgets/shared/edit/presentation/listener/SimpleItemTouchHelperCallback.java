package br.com.xpinc.widgets.shared.edit.presentation.listener;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.widgets.shared.edit.adapter.EditLabelViewHolder;
import br.com.xpinc.widgets.shared.edit.adapter.EditShortcutItemViewHolder;
import com.xpinc.soma.cells.draggable.ItemTouchHelperListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/presentation/listener/SimpleItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "", "FlutterError", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "p1", "", "IsEnabledMessage", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "p2", "ColorUtilsCompanion", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Lcom/xpinc/soma/cells/draggable/ItemTouchHelperListener;", "Lcom/xpinc/soma/cells/draggable/ItemTouchHelperListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleItemTouchHelperCallback extends ItemTouchHelper.Callback {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ItemTouchHelperListener ColorUtilsCompanion;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int IsEnabledMessage(RecyclerView p0, RecyclerView.ViewHolder p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p1 instanceof EditLabelViewHolder) {
            int i4 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return 0;
        }
        if (p1 instanceof EditShortcutItemViewHolder) {
            int i6 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                ((EditShortcutItemViewHolder) p1).ColorUtilsCompanion();
                throw null;
            }
            if (!((EditShortcutItemViewHolder) p1).ColorUtilsCompanion()) {
                return 0;
            }
        }
        int i7 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 84 / 0;
        }
        return 196611;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean ColorUtilsCompanion(RecyclerView p0, RecyclerView.ViewHolder p1, RecyclerView.ViewHolder p2) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            this.ColorUtilsCompanion.ColorUtilsCompanion(p1.getAdapterPosition(), p2.getAdapterPosition());
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            this.ColorUtilsCompanion.ColorUtilsCompanion(p1.getAdapterPosition(), p2.getAdapterPosition());
            z = true;
        }
        int i3 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 4 / 0;
        }
        return z;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewHolder, "");
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        return true ^ (i2 % 2 != 0);
    }
}
