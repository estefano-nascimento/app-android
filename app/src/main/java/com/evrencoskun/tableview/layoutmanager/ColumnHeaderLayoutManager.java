package com.evrencoskun.tableview.layoutmanager;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.util.TableViewUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ColumnHeaderLayoutManager extends LinearLayoutManager {
    public SparseIntArray IsEnabledMessage;
    private ITableView IsEnabledMessageCompanion;

    public ColumnHeaderLayoutManager(Context context, ITableView iTableView) {
        super(context);
        this.IsEnabledMessage = new SparseIntArray();
        this.IsEnabledMessageCompanion = iTableView;
        setOrientation(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i, int i2) {
        super.measureChildWithMargins(view, i, i2);
        if (this.IsEnabledMessageCompanion._BOUNDARY()) {
            return;
        }
        measureChild(view, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChild(View view, int i, int i2) {
        if (this.IsEnabledMessageCompanion._BOUNDARY()) {
            super.measureChild(view, i, i2);
            return;
        }
        int i3 = this.IsEnabledMessage.get(getPosition(view), -1);
        if (i3 != -1) {
            TableViewUtils.ColorUtils(view, i3);
        } else {
            super.measureChild(view, i, i2);
        }
    }
}
