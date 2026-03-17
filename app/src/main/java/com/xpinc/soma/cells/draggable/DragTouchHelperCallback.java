package com.xpinc.soma.cells.draggable;

import android.view.KeyEvent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\r\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017"}, d2 = {"Lcom/xpinc/soma/cells/draggable/DragTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "", "FlutterError", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "p1", "", "IsEnabledMessage", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "p2", "ColorUtilsCompanion", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Lcom/xpinc/soma/cells/draggable/ItemTouchHelperListener;", "Lcom/xpinc/soma/cells/draggable/ItemTouchHelperListener;", "ColorUtils", "Lcom/xpinc/soma/cells/draggable/DragTouchHelperCallback$DragView;", "Lcom/xpinc/soma/cells/draggable/DragTouchHelperCallback$DragView;", "DragView"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DragTouchHelperCallback extends ItemTouchHelper.Callback {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private DragView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ItemTouchHelperListener ColorUtils;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004"}, d2 = {"Lcom/xpinc/soma/cells/draggable/DragTouchHelperCallback$DragView;", "", "", "FlutterError", "()V", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface DragView {
        void FlutterError();

        void IsEnabledMessageCompanion();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean FlutterError() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int IsEnabledMessage(RecyclerView p0, RecyclerView.ViewHolder p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        return p0.getLayoutManager() instanceof GridLayoutManager ? 983055 : 196611;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean ColorUtilsCompanion(RecyclerView p0, RecyclerView.ViewHolder p1, RecyclerView.ViewHolder p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1.getItemViewType() != p2.getItemViewType()) {
            return false;
        }
        this.ColorUtils.ColorUtilsCompanion(p1.getAdapterPosition(), p2.getAdapterPosition());
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void ColorUtilsCompanion(RecyclerView.ViewHolder p0, int p1) {
        super.ColorUtilsCompanion(p0, p1);
        KeyEvent.Callback callback = p0 != null ? p0.itemView : null;
        if (p1 == 2 && (callback instanceof DragView)) {
            DragView dragView = (DragView) callback;
            this.IsEnabledMessageCompanion = dragView;
            if (dragView != null) {
                dragView.FlutterError();
                return;
            }
            return;
        }
        if (p1 == 0) {
            DragView dragView2 = this.IsEnabledMessageCompanion;
            if (dragView2 != null) {
                dragView2.IsEnabledMessageCompanion();
            }
            this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
    }
}
