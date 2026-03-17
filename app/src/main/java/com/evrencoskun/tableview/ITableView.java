package com.evrencoskun.tableview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.evrencoskun.tableview.adapter.AbstractTableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.handler.ScrollHandler;
import com.evrencoskun.tableview.handler.SelectionHandler;
import com.evrencoskun.tableview.layoutmanager.CellLayoutManager;
import com.evrencoskun.tableview.layoutmanager.ColumnHeaderLayoutManager;
import com.evrencoskun.tableview.listener.ITableViewListener;
import com.evrencoskun.tableview.listener.scroll.HorizontalRecyclerViewListener;
import com.evrencoskun.tableview.listener.scroll.VerticalRecyclerViewListener;

/* JADX INFO: loaded from: classes4.dex */
public interface ITableView {
    ITableViewListener ArtificialStackFrames();

    CellRecyclerView ColorUtils();

    CellRecyclerView ColorUtilsCompanion();

    boolean CoroutineDebuggingKt();

    CellLayoutManager FlutterError();

    boolean ICustomTabsCallback();

    boolean ICustomTabsCallbackDefault();

    boolean ICustomTabsServiceDefault();

    ColumnHeaderLayoutManager IsEnabledMessage();

    AbstractTableAdapter IsEnabledMessageCompanion();

    ScrollHandler Messages_gKt();

    HorizontalRecyclerViewListener ToggleMessage();

    LinearLayoutManager ToggleMessageCompanion();

    DividerItemDecoration WakelockPlusApi();

    SelectionHandler WakelockPlusApiCodec();

    CellRecyclerView WakelockPlusApiCompanion();

    int WakelockPlusApiCompanionExternalSyntheticLambda0();

    int WakelockPlusApiCompanionExternalSyntheticLambda1();

    int WakelockPlusApiCompanioncodec2();

    boolean _BOUNDARY();

    VerticalRecyclerViewListener _CREATION();

    void addView(View view, ViewGroup.LayoutParams layoutParams);

    Context getContext();
}
