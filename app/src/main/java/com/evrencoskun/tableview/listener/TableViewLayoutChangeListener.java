package com.evrencoskun.tableview.listener;

import android.view.View;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.layoutmanager.CellLayoutManager;

/* JADX INFO: loaded from: classes9.dex */
public class TableViewLayoutChangeListener implements View.OnLayoutChangeListener {
    private CellRecyclerView ColorUtilsCompanion;
    private CellRecyclerView FlutterError;
    private CellLayoutManager IsEnabledMessageCompanion;

    public TableViewLayoutChangeListener(ITableView iTableView) {
        this.ColorUtilsCompanion = iTableView.ColorUtils();
        this.FlutterError = iTableView.ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = iTableView.FlutterError();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (!view.isShown() || i3 - i == i7 - i5) {
            return;
        }
        if (this.FlutterError.getWidth() <= this.ColorUtilsCompanion.getWidth()) {
            if (this.ColorUtilsCompanion.getWidth() > this.FlutterError.getWidth()) {
                this.FlutterError.getLayoutParams().width = -2;
                this.FlutterError.requestLayout();
                return;
            }
            return;
        }
        CellLayoutManager cellLayoutManager = this.IsEnabledMessageCompanion;
        for (int i9 = 0; i9 < cellLayoutManager.getChildCount(); i9++) {
            CellRecyclerView cellRecyclerView = (CellRecyclerView) cellLayoutManager.getChildAt(i9);
            cellRecyclerView.getLayoutParams().width = -2;
            cellRecyclerView.requestLayout();
        }
    }
}
