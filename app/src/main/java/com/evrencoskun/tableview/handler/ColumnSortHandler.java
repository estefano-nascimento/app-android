package com.evrencoskun.tableview.handler;

import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.ColumnHeaderRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.RowHeaderRecyclerViewAdapter;
import com.evrencoskun.tableview.sort.ColumnSortStateChangedListener;
import com.evrencoskun.tableview.sort.ISortableModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ColumnSortHandler {
    private RowHeaderRecyclerViewAdapter<ISortableModel> ColorUtils;
    private CellRecyclerViewAdapter<List<ISortableModel>> FlutterError;
    private ColumnHeaderRecyclerViewAdapter IsEnabledMessageCompanion;
    private List<ColumnSortStateChangedListener> IsEnabledMessage = new ArrayList();
    private boolean ColorUtilsCompanion = true;

    public ColumnSortHandler(ITableView iTableView) {
        this.FlutterError = (CellRecyclerViewAdapter) iTableView.ColorUtils().getAdapter();
        this.ColorUtils = (RowHeaderRecyclerViewAdapter) iTableView.WakelockPlusApiCompanion().getAdapter();
        this.IsEnabledMessageCompanion = (ColumnHeaderRecyclerViewAdapter) iTableView.ColorUtilsCompanion().getAdapter();
    }
}
