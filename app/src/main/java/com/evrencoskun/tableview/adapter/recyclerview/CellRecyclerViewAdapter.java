package com.evrencoskun.tableview.adapter.recyclerview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.handler.ScrollHandler;
import com.evrencoskun.tableview.handler.SelectionHandler;
import com.evrencoskun.tableview.layoutmanager.ColumnHeaderLayoutManager;
import com.evrencoskun.tableview.layoutmanager.ColumnLayoutManager;
import com.evrencoskun.tableview.listener.itemclick.CellRecyclerViewItemClickListener;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CellRecyclerViewAdapter<C> extends AbstractRecyclerViewAdapter<C> {
    private final RecyclerView.RecycledViewPool ColorUtils;
    private int ColorUtilsCompanion;
    private ITableView FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CellRowRecyclerViewAdapter cellRowRecyclerViewAdapter = (CellRowRecyclerViewAdapter) ((CellRowViewHolder) ((AbstractViewHolder) viewHolder)).IsEnabledMessage.getAdapter();
        List list = (List) this.IsEnabledMessage.get(i);
        cellRowRecyclerViewAdapter.ColorUtils = i;
        cellRowRecyclerViewAdapter.ColorUtils(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) viewHolder;
        super.onViewAttachedToWindow(abstractViewHolder);
        CellRowViewHolder cellRowViewHolder = (CellRowViewHolder) abstractViewHolder;
        ScrollHandler scrollHandlerMessages_gKt = this.FlutterError.Messages_gKt();
        ColumnLayoutManager columnLayoutManager = (ColumnLayoutManager) cellRowViewHolder.IsEnabledMessage.getLayoutManager();
        int iFindFirstVisibleItemPosition = scrollHandlerMessages_gKt.IsEnabledMessageCompanion.findFirstVisibleItemPosition();
        ColumnHeaderLayoutManager columnHeaderLayoutManager = scrollHandlerMessages_gKt.IsEnabledMessageCompanion;
        View viewFindViewByPosition = columnHeaderLayoutManager.findViewByPosition(columnHeaderLayoutManager.findFirstVisibleItemPosition());
        columnLayoutManager.scrollToPositionWithOffset(iFindFirstVisibleItemPosition, viewFindViewByPosition != null ? viewFindViewByPosition.getLeft() : 0);
        SelectionHandler selectionHandlerWakelockPlusApiCodec = this.FlutterError.WakelockPlusApiCodec();
        if (selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion != -1 && selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == -1) {
            AbstractViewHolder abstractViewHolder2 = (AbstractViewHolder) cellRowViewHolder.IsEnabledMessage.findViewHolderForAdapterPosition(selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion);
            if (abstractViewHolder2 != null) {
                if (!this.FlutterError.CoroutineDebuggingKt()) {
                    abstractViewHolder2.itemView.setBackgroundColor(this.FlutterError.WakelockPlusApiCompanioncodec2());
                }
                abstractViewHolder2.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.SELECTED);
                return;
            }
            return;
        }
        if (selectionHandlerWakelockPlusApiCodec.IsEnabledMessage == abstractViewHolder.getAdapterPosition() && selectionHandlerWakelockPlusApiCodec.ColorUtilsCompanion == -1) {
            selectionHandlerWakelockPlusApiCodec.FlutterError(cellRowViewHolder.IsEnabledMessage, AbstractViewHolder.SelectionState.SELECTED, this.FlutterError.WakelockPlusApiCompanioncodec2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) viewHolder;
        super.onViewDetachedFromWindow(abstractViewHolder);
        this.FlutterError.WakelockPlusApiCodec().FlutterError(((CellRowViewHolder) abstractViewHolder).IsEnabledMessage, AbstractViewHolder.SelectionState.UNSELECTED, this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) viewHolder;
        super.onViewRecycled(abstractViewHolder);
        ((CellRowViewHolder) abstractViewHolder).IsEnabledMessage.ColorUtilsCompanion = 0;
    }

    public CellRecyclerViewAdapter(Context context, List<C> list, ITableView iTableView) {
        super(context, list);
        this.ColorUtilsCompanion = 0;
        this.FlutterError = iTableView;
        this.ColorUtils = new RecyclerView.RecycledViewPool();
    }

    static class CellRowViewHolder extends AbstractViewHolder {
        final CellRecyclerView IsEnabledMessage;

        CellRowViewHolder(View view) {
            super(view);
            this.IsEnabledMessage = (CellRecyclerView) view;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        CellRecyclerView cellRecyclerView = new CellRecyclerView(this.IsEnabledMessageCompanion);
        cellRecyclerView.setRecycledViewPool(this.ColorUtils);
        if (this.FlutterError.ICustomTabsCallback()) {
            cellRecyclerView.addItemDecoration(this.FlutterError.WakelockPlusApi());
        }
        cellRecyclerView.setHasFixedSize(this.FlutterError._BOUNDARY());
        cellRecyclerView.addOnItemTouchListener(this.FlutterError.ToggleMessage());
        if (this.FlutterError.ICustomTabsCallbackDefault()) {
            cellRecyclerView.addOnItemTouchListener(new CellRecyclerViewItemClickListener(cellRecyclerView, this.FlutterError));
        }
        cellRecyclerView.setLayoutManager(new ColumnLayoutManager(this.IsEnabledMessageCompanion, this.FlutterError));
        cellRecyclerView.setAdapter(new CellRowRecyclerViewAdapter(this.IsEnabledMessageCompanion, this.FlutterError));
        cellRecyclerView.setId(this.ColorUtilsCompanion);
        this.ColorUtilsCompanion++;
        return new CellRowViewHolder(cellRecyclerView);
    }
}
