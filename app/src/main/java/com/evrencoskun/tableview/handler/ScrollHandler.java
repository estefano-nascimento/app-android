package com.evrencoskun.tableview.handler;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.layoutmanager.CellLayoutManager;
import com.evrencoskun.tableview.layoutmanager.ColumnHeaderLayoutManager;

/* JADX INFO: loaded from: classes4.dex */
public class ScrollHandler {
    public CellLayoutManager ColorUtilsCompanion;
    public LinearLayoutManager FlutterError;
    public ITableView IsEnabledMessage;
    public ColumnHeaderLayoutManager IsEnabledMessageCompanion;

    public ScrollHandler(ITableView iTableView) {
        this.IsEnabledMessage = iTableView;
        this.ColorUtilsCompanion = iTableView.FlutterError();
        this.FlutterError = iTableView.ToggleMessageCompanion();
        this.IsEnabledMessageCompanion = iTableView.IsEnabledMessage();
    }
}
