package com.evrencoskun.tableview.handler;

import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.AbstractTableAdapter;
import com.evrencoskun.tableview.adapter.AdapterDataSetChangedListener;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.RowHeaderRecyclerViewAdapter;
import com.evrencoskun.tableview.filter.IFilterableModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FilterHandler<T extends IFilterableModel> {
    private CellRecyclerViewAdapter<List<T>> ColorUtils;
    private AdapterDataSetChangedListener ColorUtilsCompanion = new AdapterDataSetChangedListener() { // from class: com.evrencoskun.tableview.handler.FilterHandler.1
        @Override // com.evrencoskun.tableview.adapter.AdapterDataSetChangedListener
        public final void ColorUtils(List list) {
            FilterHandler.this.IsEnabledMessageCompanion = new ArrayList(list);
        }

        @Override // com.evrencoskun.tableview.adapter.AdapterDataSetChangedListener
        public final void FlutterError(List list) {
            FilterHandler.this.IsEnabledMessage = new ArrayList(list);
        }
    };
    private RowHeaderRecyclerViewAdapter<T> FlutterError;
    private List<List<T>> IsEnabledMessage;
    private List<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public FilterHandler(ITableView iTableView) {
        AbstractTableAdapter abstractTableAdapterIsEnabledMessageCompanion = iTableView.IsEnabledMessageCompanion();
        AdapterDataSetChangedListener adapterDataSetChangedListener = this.ColorUtilsCompanion;
        if (abstractTableAdapterIsEnabledMessageCompanion.FlutterError == 0) {
            abstractTableAdapterIsEnabledMessageCompanion.FlutterError = new ArrayList();
        }
        abstractTableAdapterIsEnabledMessageCompanion.FlutterError.add((AdapterDataSetChangedListener<CH, RH, C>) adapterDataSetChangedListener);
        this.ColorUtils = (CellRecyclerViewAdapter) iTableView.ColorUtils().getAdapter();
        this.FlutterError = (RowHeaderRecyclerViewAdapter) iTableView.WakelockPlusApiCompanion().getAdapter();
    }
}
