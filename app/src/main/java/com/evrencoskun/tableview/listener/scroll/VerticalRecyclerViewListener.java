package com.evrencoskun.tableview.listener.scroll;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class VerticalRecyclerViewListener extends RecyclerView.OnScrollListener implements RecyclerView.OnItemTouchListener {
    private CellRecyclerView ColorUtilsCompanion;
    private boolean FlutterError;
    private RecyclerView Messages_gKt;
    private int ToggleMessageCompanion;
    private CellRecyclerView WakelockPlusApiCompanion;
    private RecyclerView IsEnabledMessageCompanion = null;
    private float ColorUtils = 0.0f;
    private float IsEnabledMessage = 0.0f;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(boolean z) {
    }

    public VerticalRecyclerViewListener(ITableView iTableView) {
        this.WakelockPlusApiCompanion = iTableView.WakelockPlusApiCompanion();
        this.ColorUtilsCompanion = iTableView.ColorUtils();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView == this.ColorUtilsCompanion) {
            super.onScrolled(recyclerView, i, i2);
        } else if (recyclerView == this.WakelockPlusApiCompanion) {
            super.onScrolled(recyclerView, i, i2);
            this.ColorUtilsCompanion.scrollBy(0, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            recyclerView.removeOnScrollListener(this);
            this.FlutterError = false;
            this.IsEnabledMessageCompanion = null;
        }
    }

    public final void IsEnabledMessage(boolean z) {
        RecyclerView recyclerView = this.Messages_gKt;
        CellRecyclerView cellRecyclerView = this.ColorUtilsCompanion;
        if (recyclerView == cellRecyclerView) {
            cellRecyclerView.removeOnScrollListener(this);
            this.ColorUtilsCompanion.stopScroll();
            return;
        }
        this.WakelockPlusApiCompanion.removeOnScrollListener(this);
        this.WakelockPlusApiCompanion.stopScroll();
        if (z) {
            this.ColorUtilsCompanion.removeOnScrollListener(this);
            this.ColorUtilsCompanion.stopScroll();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean ColorUtilsCompanion(RecyclerView recyclerView, MotionEvent motionEvent) {
        RecyclerView recyclerView2 = this.IsEnabledMessageCompanion;
        if (recyclerView2 != null && recyclerView != recyclerView2) {
            return true;
        }
        if (motionEvent.getAction() == 2) {
            if (this.ColorUtils == 0.0f) {
                this.ColorUtils = motionEvent.getX();
            }
            if (this.IsEnabledMessage == 0.0f) {
                this.IsEnabledMessage = motionEvent.getY();
            }
            float fAbs = Math.abs(this.ColorUtils - motionEvent.getX());
            float fAbs2 = Math.abs(this.IsEnabledMessage - motionEvent.getY());
            this.ColorUtils = motionEvent.getX();
            this.IsEnabledMessage = motionEvent.getY();
            if (fAbs > fAbs2) {
                this.IsEnabledMessageCompanion = null;
                return false;
            }
        }
        if (motionEvent.getAction() == 0) {
            this.IsEnabledMessageCompanion = recyclerView;
            if (recyclerView.getScrollState() == 0) {
                RecyclerView recyclerView3 = this.Messages_gKt;
                if (recyclerView3 != null && recyclerView != recyclerView3) {
                    IsEnabledMessage(false);
                }
                this.ToggleMessageCompanion = ((CellRecyclerView) recyclerView).FlutterError;
                recyclerView.addOnScrollListener(this);
                this.FlutterError = false;
            }
        } else if (motionEvent.getAction() == 2) {
            this.IsEnabledMessageCompanion = recyclerView;
            this.FlutterError = true;
        } else if (motionEvent.getAction() == 1) {
            this.IsEnabledMessageCompanion = null;
            if (this.ToggleMessageCompanion == ((CellRecyclerView) recyclerView).FlutterError && !this.FlutterError && recyclerView.getScrollState() == 0) {
                recyclerView.removeOnScrollListener(this);
            }
            this.Messages_gKt = recyclerView;
        }
        return false;
    }
}
