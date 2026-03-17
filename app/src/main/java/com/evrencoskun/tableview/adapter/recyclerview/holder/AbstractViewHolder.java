package com.evrencoskun.tableview.adapter.recyclerview.holder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractViewHolder extends RecyclerView.ViewHolder {
    private SelectionState ColorUtilsCompanion;

    public enum SelectionState {
        SELECTED,
        UNSELECTED,
        SHADOWED
    }

    public static boolean ColorUtils() {
        return false;
    }

    public AbstractViewHolder(View view) {
        super(view);
        this.ColorUtilsCompanion = SelectionState.UNSELECTED;
    }

    public final void IsEnabledMessageCompanion(SelectionState selectionState) {
        this.ColorUtilsCompanion = selectionState;
        if (selectionState == SelectionState.SELECTED) {
            this.itemView.setSelected(true);
        } else if (selectionState == SelectionState.UNSELECTED) {
            this.itemView.setSelected(false);
        }
    }
}
