package com.evrencoskun.tableview.adapter.recyclerview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.ITableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.handler.SelectionHandler;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RowHeaderRecyclerViewAdapter<RH> extends AbstractRecyclerViewAdapter<RH> {
    private ITableView ColorUtilsCompanion;
    private ITableAdapter FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        this.FlutterError.IsEnabledMessageCompanion((AbstractViewHolder) viewHolder, FlutterError(i), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.FlutterError.ColorUtils(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewHolder.SelectionState selectionState;
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) viewHolder;
        super.onViewAttachedToWindow(abstractViewHolder);
        SelectionHandler selectionHandlerWakelockPlusApiCodec = this.ColorUtilsCompanion.WakelockPlusApiCodec();
        int adapterPosition = abstractViewHolder.getAdapterPosition();
        if ((selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == adapterPosition && selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion != -1) || (selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == -1 && selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion != -1)) {
            selectionState = AbstractViewHolder.SelectionState.SHADOWED;
        } else if (selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == adapterPosition && selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == -1) {
            selectionState = AbstractViewHolder.SelectionState.SELECTED;
        } else {
            selectionState = AbstractViewHolder.SelectionState.UNSELECTED;
        }
        if (!this.ColorUtilsCompanion.CoroutineDebuggingKt()) {
            SelectionHandler selectionHandlerWakelockPlusApiCodec2 = this.ColorUtilsCompanion.WakelockPlusApiCodec();
            if (selectionHandlerWakelockPlusApiCodec2.IsEnabledMessageCompanion && selectionState == AbstractViewHolder.SelectionState.SHADOWED) {
                abstractViewHolder.itemView.setBackgroundColor(selectionHandlerWakelockPlusApiCodec2.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0());
            } else if (selectionState == AbstractViewHolder.SelectionState.SELECTED) {
                abstractViewHolder.itemView.setBackgroundColor(selectionHandlerWakelockPlusApiCodec2.FlutterError.WakelockPlusApiCompanioncodec2());
            } else {
                abstractViewHolder.itemView.setBackgroundColor(selectionHandlerWakelockPlusApiCodec2.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
            }
        }
        abstractViewHolder.IsEnabledMessageCompanion(selectionState);
    }

    public RowHeaderRecyclerViewAdapter(Context context, List<RH> list, ITableAdapter iTableAdapter) {
        super(context, list);
        this.FlutterError = iTableAdapter;
        this.ColorUtilsCompanion = iTableAdapter.IsEnabledMessageCompanion();
    }

    @Override // com.evrencoskun.tableview.adapter.recyclerview.AbstractRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.FlutterError.FlutterError(i);
    }
}
