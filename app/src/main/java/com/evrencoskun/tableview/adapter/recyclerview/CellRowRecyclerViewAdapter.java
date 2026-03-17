package com.evrencoskun.tableview.adapter.recyclerview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.ITableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.handler.SelectionHandler;

/* JADX INFO: loaded from: classes4.dex */
public class CellRowRecyclerViewAdapter<C> extends AbstractRecyclerViewAdapter<C> {
    public int ColorUtils;
    private ITableAdapter ColorUtilsCompanion;
    private ITableView FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        this.ColorUtilsCompanion.ColorUtilsCompanion((AbstractViewHolder) viewHolder, FlutterError(i), this.ColorUtils);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.ColorUtilsCompanion.IsEnabledMessage(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        return AbstractViewHolder.ColorUtils();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewHolder.SelectionState selectionState;
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) viewHolder;
        super.onViewAttachedToWindow(abstractViewHolder);
        SelectionHandler selectionHandlerWakelockPlusApiCodec = this.FlutterError.WakelockPlusApiCodec();
        int adapterPosition = abstractViewHolder.getAdapterPosition();
        int i = this.ColorUtils;
        if ((selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == adapterPosition && selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == i) || ((selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == adapterPosition && selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == -1) || (selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == i && selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == -1))) {
            selectionState = AbstractViewHolder.SelectionState.SELECTED;
        } else {
            selectionState = AbstractViewHolder.SelectionState.UNSELECTED;
        }
        if (!this.FlutterError.CoroutineDebuggingKt()) {
            if (selectionState == AbstractViewHolder.SelectionState.SELECTED) {
                abstractViewHolder.itemView.setBackgroundColor(this.FlutterError.WakelockPlusApiCompanioncodec2());
            } else {
                abstractViewHolder.itemView.setBackgroundColor(this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
            }
        }
        abstractViewHolder.IsEnabledMessageCompanion(selectionState);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled((AbstractViewHolder) viewHolder);
    }

    public CellRowRecyclerViewAdapter(Context context, ITableView iTableView) {
        super(context, null);
        this.ColorUtilsCompanion = iTableView.IsEnabledMessageCompanion();
        this.FlutterError = iTableView;
    }

    @Override // com.evrencoskun.tableview.adapter.recyclerview.AbstractRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(i);
    }
}
