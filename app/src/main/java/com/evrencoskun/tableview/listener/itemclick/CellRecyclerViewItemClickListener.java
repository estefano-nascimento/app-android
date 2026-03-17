package com.evrencoskun.tableview.listener.itemclick;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRowRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.handler.SelectionHandler;

/* JADX INFO: loaded from: classes4.dex */
public class CellRecyclerViewItemClickListener extends AbstractItemClickListener {
    private CellRecyclerView ColorUtilsCompanion;

    public CellRecyclerViewItemClickListener(CellRecyclerView cellRecyclerView, ITableView iTableView) {
        super(cellRecyclerView, iTableView);
        this.ColorUtilsCompanion = iTableView.ColorUtils();
    }

    @Override // com.evrencoskun.tableview.listener.itemclick.AbstractItemClickListener
    protected final boolean IsEnabledMessage(RecyclerView recyclerView, MotionEvent motionEvent) {
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
        if (viewFindChildViewUnder == null) {
            return false;
        }
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) this.IsEnabledMessageCompanion.getChildViewHolder(viewFindChildViewUnder);
        CellRowRecyclerViewAdapter cellRowRecyclerViewAdapter = (CellRowRecyclerViewAdapter) this.IsEnabledMessageCompanion.getAdapter();
        int adapterPosition = abstractViewHolder.getAdapterPosition();
        int i = cellRowRecyclerViewAdapter.ColorUtils;
        if (!this.FlutterError.CoroutineDebuggingKt()) {
            SelectionHandler selectionHandler = this.ColorUtils;
            selectionHandler.FlutterError(abstractViewHolder);
            selectionHandler.ColorUtilsCompanion = adapterPosition;
            selectionHandler.IsEnabledMessage = i;
            if (selectionHandler.IsEnabledMessageCompanion) {
                selectionHandler.IsEnabledMessage();
            }
        }
        IsEnabledMessageCompanion();
        return true;
    }

    @Override // com.evrencoskun.tableview.listener.itemclick.AbstractItemClickListener
    protected final void IsEnabledMessage(MotionEvent motionEvent) {
        View viewFindChildViewUnder;
        if (this.IsEnabledMessageCompanion.getScrollState() == 0 && this.ColorUtilsCompanion.getScrollState() == 0 && (viewFindChildViewUnder = this.IsEnabledMessageCompanion.findChildViewUnder(motionEvent.getX(), motionEvent.getY())) != null) {
            RecyclerView.ViewHolder childViewHolder = this.IsEnabledMessageCompanion.getChildViewHolder(viewFindChildViewUnder);
            CellRowRecyclerViewAdapter cellRowRecyclerViewAdapter = (CellRowRecyclerViewAdapter) this.IsEnabledMessageCompanion.getAdapter();
            IsEnabledMessageCompanion();
            childViewHolder.getAdapterPosition();
            int i = cellRowRecyclerViewAdapter.ColorUtils;
        }
    }

    @Override // com.evrencoskun.tableview.listener.itemclick.AbstractItemClickListener
    protected final boolean ColorUtils(MotionEvent motionEvent) {
        View viewFindChildViewUnder = this.IsEnabledMessageCompanion.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
        if (viewFindChildViewUnder == null) {
            return false;
        }
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) this.IsEnabledMessageCompanion.getChildViewHolder(viewFindChildViewUnder);
        CellRowRecyclerViewAdapter cellRowRecyclerViewAdapter = (CellRowRecyclerViewAdapter) this.IsEnabledMessageCompanion.getAdapter();
        int adapterPosition = abstractViewHolder.getAdapterPosition();
        int i = cellRowRecyclerViewAdapter.ColorUtils;
        if (!this.FlutterError.CoroutineDebuggingKt()) {
            SelectionHandler selectionHandler = this.ColorUtils;
            selectionHandler.FlutterError(abstractViewHolder);
            selectionHandler.ColorUtilsCompanion = adapterPosition;
            selectionHandler.IsEnabledMessage = i;
            if (selectionHandler.IsEnabledMessageCompanion) {
                selectionHandler.IsEnabledMessage();
            }
        }
        IsEnabledMessageCompanion();
        return true;
    }
}
