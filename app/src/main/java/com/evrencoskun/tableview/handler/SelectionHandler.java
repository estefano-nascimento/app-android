package com.evrencoskun.tableview.handler;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.layoutmanager.CellLayoutManager;

/* JADX INFO: loaded from: classes4.dex */
public class SelectionHandler {
    private CellLayoutManager ColorUtils;
    public ITableView FlutterError;
    private CellRecyclerView ToggleMessageCompanion;
    private AbstractViewHolder WakelockPlusApi;
    private CellRecyclerView WakelockPlusApiCompanion;
    public int IsEnabledMessage = -1;
    public int ColorUtilsCompanion = -1;
    public boolean IsEnabledMessageCompanion = true;

    public SelectionHandler(ITableView iTableView) {
        this.FlutterError = iTableView;
        this.WakelockPlusApiCompanion = iTableView.ColorUtilsCompanion();
        this.ToggleMessageCompanion = this.FlutterError.WakelockPlusApiCompanion();
        this.ColorUtils = this.FlutterError.FlutterError();
    }

    public final void FlutterError(AbstractViewHolder abstractViewHolder) {
        int i = this.ColorUtilsCompanion;
        if (i != -1 && this.IsEnabledMessage != -1) {
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
            AbstractViewHolder abstractViewHolder2 = (AbstractViewHolder) this.ToggleMessageCompanion.findViewHolderForAdapterPosition(this.IsEnabledMessage);
            if (abstractViewHolder2 != null) {
                abstractViewHolder2.itemView.setBackgroundColor(iWakelockPlusApiCompanionExternalSyntheticLambda1);
                abstractViewHolder2.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.UNSELECTED);
            }
            AbstractViewHolder abstractViewHolder3 = (AbstractViewHolder) this.WakelockPlusApiCompanion.findViewHolderForAdapterPosition(this.ColorUtilsCompanion);
            if (abstractViewHolder3 != null) {
                abstractViewHolder3.itemView.setBackgroundColor(iWakelockPlusApiCompanionExternalSyntheticLambda1);
                abstractViewHolder3.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.UNSELECTED);
            }
        } else if (i == -1) {
            int i2 = this.IsEnabledMessage;
            if (i2 != -1) {
                ColorUtils(i2, false);
                FlutterError(this.WakelockPlusApiCompanion, AbstractViewHolder.SelectionState.UNSELECTED, this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
            }
        } else {
            IsEnabledMessage(i, false);
            FlutterError(this.ToggleMessageCompanion, AbstractViewHolder.SelectionState.UNSELECTED, this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
        }
        AbstractViewHolder abstractViewHolder4 = this.WakelockPlusApi;
        if (abstractViewHolder4 != null) {
            abstractViewHolder4.itemView.setBackgroundColor(this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
            this.WakelockPlusApi.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.UNSELECTED);
        }
        CellLayoutManager cellLayoutManager = this.ColorUtils;
        int i3 = this.ColorUtilsCompanion;
        CellRecyclerView cellRecyclerView = (CellRecyclerView) cellLayoutManager.findViewByPosition(this.IsEnabledMessage);
        AbstractViewHolder abstractViewHolder5 = cellRecyclerView != null ? (AbstractViewHolder) cellRecyclerView.findViewHolderForAdapterPosition(i3) : null;
        if (abstractViewHolder5 != null) {
            abstractViewHolder5.itemView.setBackgroundColor(this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1());
            abstractViewHolder5.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.UNSELECTED);
        }
        this.WakelockPlusApi = abstractViewHolder;
        abstractViewHolder.itemView.setBackgroundColor(this.FlutterError.WakelockPlusApiCompanioncodec2());
        this.WakelockPlusApi.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.SELECTED);
    }

    public final void IsEnabledMessageCompanion() {
        ColorUtils(this.IsEnabledMessage, true);
        if (this.IsEnabledMessageCompanion) {
            FlutterError(this.WakelockPlusApiCompanion, AbstractViewHolder.SelectionState.SHADOWED, this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0());
        }
    }

    public final void IsEnabledMessage() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0();
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) this.ToggleMessageCompanion.findViewHolderForAdapterPosition(this.IsEnabledMessage);
        if (abstractViewHolder != null) {
            abstractViewHolder.itemView.setBackgroundColor(iWakelockPlusApiCompanionExternalSyntheticLambda0);
            abstractViewHolder.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.SHADOWED);
        }
        AbstractViewHolder abstractViewHolder2 = (AbstractViewHolder) this.WakelockPlusApiCompanion.findViewHolderForAdapterPosition(this.ColorUtilsCompanion);
        if (abstractViewHolder2 != null) {
            abstractViewHolder2.itemView.setBackgroundColor(iWakelockPlusApiCompanionExternalSyntheticLambda0);
            abstractViewHolder2.IsEnabledMessageCompanion(AbstractViewHolder.SelectionState.SHADOWED);
        }
    }

    public final void ColorUtilsCompanion() {
        IsEnabledMessage(this.ColorUtilsCompanion, true);
        FlutterError(this.ToggleMessageCompanion, AbstractViewHolder.SelectionState.SHADOWED, this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0());
    }

    private void ColorUtils(int i, boolean z) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        AbstractViewHolder.SelectionState selectionState = AbstractViewHolder.SelectionState.UNSELECTED;
        if (z) {
            iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError.WakelockPlusApiCompanioncodec2();
            selectionState = AbstractViewHolder.SelectionState.SELECTED;
        }
        CellRecyclerView cellRecyclerView = (CellRecyclerView) this.ColorUtils.findViewByPosition(i);
        if (cellRecyclerView == null) {
            return;
        }
        FlutterError(cellRecyclerView, selectionState, iWakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    private void IsEnabledMessage(int i, boolean z) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        AbstractViewHolder.SelectionState selectionState = AbstractViewHolder.SelectionState.UNSELECTED;
        if (z) {
            iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError.WakelockPlusApiCompanioncodec2();
            selectionState = AbstractViewHolder.SelectionState.SELECTED;
        }
        for (int iFindFirstVisibleItemPosition = this.ColorUtils.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < this.ColorUtils.findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition++) {
            AbstractViewHolder abstractViewHolder = (AbstractViewHolder) ((CellRecyclerView) this.ColorUtils.findViewByPosition(iFindFirstVisibleItemPosition)).findViewHolderForAdapterPosition(i);
            if (abstractViewHolder != null) {
                abstractViewHolder.itemView.setBackgroundColor(iWakelockPlusApiCompanionExternalSyntheticLambda1);
                abstractViewHolder.IsEnabledMessageCompanion(selectionState);
            }
        }
    }

    public final void FlutterError(CellRecyclerView cellRecyclerView, AbstractViewHolder.SelectionState selectionState, int i) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) cellRecyclerView.getLayoutManager();
        for (int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < linearLayoutManager.findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition++) {
            AbstractViewHolder abstractViewHolder = (AbstractViewHolder) cellRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (abstractViewHolder != null) {
                if (!this.FlutterError.CoroutineDebuggingKt()) {
                    abstractViewHolder.itemView.setBackgroundColor(i);
                }
                abstractViewHolder.IsEnabledMessageCompanion(selectionState);
            }
        }
    }
}
