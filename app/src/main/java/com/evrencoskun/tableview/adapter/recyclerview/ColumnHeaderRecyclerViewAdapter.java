package com.evrencoskun.tableview.adapter.recyclerview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.ITableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractSorterViewHolder;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.handler.SelectionHandler;
import com.evrencoskun.tableview.sort.ColumnSortHelper;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ColumnHeaderRecyclerViewAdapter<CH> extends AbstractRecyclerViewAdapter<CH> {
    private ITableAdapter ColorUtils;
    private ColumnSortHelper ColorUtilsCompanion;
    private ITableView FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        this.ColorUtils.ColorUtilsCompanion((AbstractViewHolder) viewHolder, FlutterError(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.ColorUtils.ColorUtilsCompanion(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewHolder.SelectionState selectionState;
        ColumnSortHelper.Directive directive;
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) viewHolder;
        super.onViewAttachedToWindow(abstractViewHolder);
        SelectionHandler selectionHandlerWakelockPlusApiCodec = this.FlutterError.WakelockPlusApiCodec();
        int adapterPosition = abstractViewHolder.getAdapterPosition();
        if ((selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == adapterPosition && selectionHandlerWakelockPlusApiCodec.IsEnabledMessage != -1) || (selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == -1 && selectionHandlerWakelockPlusApiCodec.IsEnabledMessage != -1)) {
            selectionState = AbstractViewHolder.SelectionState.SHADOWED;
        } else if (selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == adapterPosition && selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == -1) {
            selectionState = AbstractViewHolder.SelectionState.SELECTED;
        } else {
            selectionState = AbstractViewHolder.SelectionState.UNSELECTED;
        }
        if (!this.FlutterError.CoroutineDebuggingKt()) {
            SelectionHandler selectionHandlerWakelockPlusApiCodec2 = this.FlutterError.WakelockPlusApiCodec();
            if (selectionHandlerWakelockPlusApiCodec2.IsEnabledMessageCompanion && selectionState == AbstractViewHolder.SelectionState.SHADOWED) {
                abstractViewHolder.itemView.setBackgroundColor(selectionHandlerWakelockPlusApiCodec2.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0());
            } else if (selectionState == AbstractViewHolder.SelectionState.SELECTED) {
                abstractViewHolder.itemView.setBackgroundColor(selectionHandlerWakelockPlusApiCodec2.FlutterError.WakelockPlusApiCompanioncodec2());
            } else {
                abstractViewHolder.itemView.setBackgroundColor(selectionHandlerWakelockPlusApiCodec2.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
            }
        }
        abstractViewHolder.IsEnabledMessageCompanion(selectionState);
        if (this.FlutterError.ICustomTabsServiceDefault() && (abstractViewHolder instanceof AbstractSorterViewHolder)) {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new ColumnSortHelper(this.FlutterError.IsEnabledMessage());
            }
            ColumnSortHelper columnSortHelper = this.ColorUtilsCompanion;
            int adapterPosition2 = abstractViewHolder.getAdapterPosition();
            int i = 0;
            while (true) {
                if (i >= columnSortHelper.FlutterError.size()) {
                    directive = ColumnSortHelper.IsEnabledMessage;
                    break;
                }
                directive = columnSortHelper.FlutterError.get(i);
                if (directive.ColorUtils == adapterPosition2) {
                    break;
                } else {
                    i++;
                }
            }
            ((AbstractSorterViewHolder) abstractViewHolder).ColorUtilsCompanion = directive.ColorUtilsCompanion;
        }
    }

    public ColumnHeaderRecyclerViewAdapter(Context context, List<CH> list, ITableAdapter iTableAdapter) {
        super(context, list);
        this.ColorUtils = iTableAdapter;
        this.FlutterError = iTableAdapter.IsEnabledMessageCompanion();
    }

    @Override // com.evrencoskun.tableview.adapter.recyclerview.AbstractRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.ColorUtils.IsEnabledMessage(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return super.getItemId(i);
    }
}
