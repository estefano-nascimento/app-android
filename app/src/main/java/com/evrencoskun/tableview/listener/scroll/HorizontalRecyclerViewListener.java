package com.evrencoskun.tableview.listener.scroll;

import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class HorizontalRecyclerViewListener extends RecyclerView.OnScrollListener implements RecyclerView.OnItemTouchListener {
    public int ColorUtils = 0;
    private RecyclerView ColorUtilsCompanion = null;
    private RecyclerView.LayoutManager FlutterError;
    private CellRecyclerView IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    private VerticalRecyclerViewListener Messages_gKt;
    private boolean ToggleMessage;
    private RecyclerView ToggleMessageCompanion;
    private int WakelockPlusApi;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(boolean z) {
    }

    public HorizontalRecyclerViewListener(ITableView iTableView) {
        this.IsEnabledMessage = iTableView.ColorUtilsCompanion();
        this.FlutterError = iTableView.ColorUtils().getLayoutManager();
        this.Messages_gKt = iTableView._CREATION();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean ColorUtilsCompanion(RecyclerView recyclerView, MotionEvent motionEvent) {
        RecyclerView recyclerView2 = this.ColorUtilsCompanion;
        if (recyclerView2 != null && recyclerView != recyclerView2) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.ColorUtilsCompanion = recyclerView;
            if (recyclerView.getScrollState() == 0) {
                RecyclerView recyclerView3 = this.ToggleMessageCompanion;
                if (recyclerView3 != null && recyclerView != recyclerView3) {
                    CellRecyclerView cellRecyclerView = this.IsEnabledMessage;
                    if (recyclerView3 == cellRecyclerView) {
                        cellRecyclerView.removeOnScrollListener(this);
                        this.IsEnabledMessage.stopScroll();
                    } else {
                        int i = 0;
                        while (true) {
                            if (i >= this.FlutterError.getChildCount()) {
                                i = -1;
                                break;
                            }
                            if (this.FlutterError.getChildAt(i) == recyclerView3) {
                                break;
                            }
                            i++;
                        }
                        if (i >= 0 && i < this.FlutterError.getChildCount() && !((CellRecyclerView) this.ToggleMessageCompanion).IsEnabledMessage) {
                            ((RecyclerView) this.FlutterError.getChildAt(i)).removeOnScrollListener(this);
                            this.ToggleMessageCompanion.getId();
                            ((RecyclerView) this.FlutterError.getChildAt(i)).stopScroll();
                        }
                    }
                }
                this.WakelockPlusApi = ((CellRecyclerView) recyclerView).ColorUtilsCompanion;
                recyclerView.addOnScrollListener(this);
                recyclerView.getId();
            }
        } else if (motionEvent.getAction() == 2) {
            this.ColorUtilsCompanion = recyclerView;
            this.ToggleMessage = true;
        } else if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 3) {
                FlutterError(recyclerView);
                recyclerView.removeOnScrollListener(this);
                recyclerView.getId();
                this.ToggleMessage = false;
                this.ToggleMessageCompanion = recyclerView;
                this.ColorUtilsCompanion = null;
            }
        } else {
            this.ColorUtilsCompanion = null;
            if (this.WakelockPlusApi == ((CellRecyclerView) recyclerView).ColorUtilsCompanion && !this.ToggleMessage) {
                recyclerView.removeOnScrollListener(this);
                recyclerView.getId();
            }
            this.ToggleMessageCompanion = recyclerView;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView == this.IsEnabledMessage) {
            super.onScrolled(recyclerView, i, i2);
            for (int i3 = 0; i3 < this.FlutterError.getChildCount(); i3++) {
                ((CellRecyclerView) this.FlutterError.getChildAt(i3)).scrollBy(i, 0);
            }
            return;
        }
        super.onScrolled(recyclerView, i, i2);
        for (int i4 = 0; i4 < this.FlutterError.getChildCount(); i4++) {
            CellRecyclerView cellRecyclerView = (CellRecyclerView) this.FlutterError.getChildAt(i4);
            if (cellRecyclerView != recyclerView) {
                cellRecyclerView.scrollBy(i, 0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            FlutterError(recyclerView);
            recyclerView.removeOnScrollListener(this);
            recyclerView.getId();
            this.ToggleMessage = false;
            this.Messages_gKt.IsEnabledMessage(this.ToggleMessageCompanion != this.IsEnabledMessage);
        }
    }

    private void FlutterError(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        this.IsEnabledMessageCompanion = iFindFirstCompletelyVisibleItemPosition;
        if (iFindFirstCompletelyVisibleItemPosition == -1) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            this.IsEnabledMessageCompanion = iFindFirstVisibleItemPosition;
            if (iFindFirstVisibleItemPosition != linearLayoutManager.findLastVisibleItemPosition()) {
                this.IsEnabledMessageCompanion++;
            }
        }
        this.ColorUtils = linearLayoutManager.findViewByPosition(this.IsEnabledMessageCompanion).getLeft();
    }
}
