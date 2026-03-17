package com.evrencoskun.tableview.layoutmanager;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.util.TableViewUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ColumnLayoutManager extends LinearLayoutManager {
    private CellRecyclerView ColorUtils;
    int ColorUtilsCompanion;
    private ColumnHeaderLayoutManager FlutterError;
    private CellLayoutManager IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private ITableView Messages_gKt;
    private CellRecyclerView ToggleMessage;
    private int WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;

    public ColumnLayoutManager(Context context, ITableView iTableView) {
        super(context);
        this.ColorUtilsCompanion = 0;
        this.Messages_gKt = iTableView;
        this.ToggleMessage = iTableView.ColorUtilsCompanion();
        this.FlutterError = this.Messages_gKt.IsEnabledMessage();
        this.IsEnabledMessage = this.Messages_gKt.FlutterError();
        setOrientation(0);
        setRecycleChildrenOnDetach(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        CellRecyclerView cellRecyclerView = (CellRecyclerView) recyclerView;
        this.ColorUtils = cellRecyclerView;
        this.WakelockPlusApi = this.IsEnabledMessage.getPosition(cellRecyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i, int i2) {
        super.measureChildWithMargins(view, i, i2);
        if (this.Messages_gKt._BOUNDARY()) {
            return;
        }
        measureChild(view, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChild(View view, int i, int i2) {
        int i3;
        int position = getPosition(view);
        SparseIntArray sparseIntArray = this.IsEnabledMessage.IsEnabledMessage.get(this.WakelockPlusApi);
        int iMax = sparseIntArray != null ? sparseIntArray.get(position, -1) : -1;
        int measuredWidth = this.FlutterError.IsEnabledMessage.get(position, -1);
        if (iMax != -1 && iMax == measuredWidth) {
            if (view.getMeasuredWidth() != iMax) {
                TableViewUtils.ColorUtils(view, iMax);
            }
        } else {
            View viewFindViewByPosition = this.FlutterError.findViewByPosition(position);
            if (viewFindViewByPosition == null) {
                return;
            }
            int i4 = this.WakelockPlusApi;
            if (iMax == -1) {
                iMax = view.getMeasuredWidth();
            }
            if (measuredWidth == -1) {
                measuredWidth = viewFindViewByPosition.getMeasuredWidth();
            }
            if (iMax != 0) {
                iMax = Math.max(iMax, measuredWidth);
                if (iMax != viewFindViewByPosition.getWidth()) {
                    TableViewUtils.ColorUtils(viewFindViewByPosition, iMax);
                    this.IsEnabledMessageCompanion = true;
                    this.WakelockPlusApiCompanion = true;
                }
                this.FlutterError.IsEnabledMessage.put(position, iMax);
            }
            TableViewUtils.ColorUtils(view, iMax);
            this.IsEnabledMessage.IsEnabledMessage(i4, position, iMax);
        }
        int i5 = this.WakelockPlusApi;
        if (this.WakelockPlusApiCompanion && !(!this.ColorUtils.IsEnabledMessage)) {
            CellLayoutManager cellLayoutManager = this.IsEnabledMessage;
            if (cellLayoutManager.ColorUtils.ColorUtils().getScrollState() == 0) {
                int iFindLastVisibleItemPosition = cellLayoutManager.findLastVisibleItemPosition();
                if (((CellRecyclerView) cellLayoutManager.findViewByPosition(iFindLastVisibleItemPosition)) != null && ((i5 == iFindLastVisibleItemPosition || ((!r8.IsEnabledMessage) && i5 == iFindLastVisibleItemPosition - 1)) && ((i3 = this.ColorUtilsCompanion) <= 0 ? !(i3 >= 0 || position != findFirstVisibleItemPosition()) : position == findLastVisibleItemPosition()))) {
                    if (this.ColorUtilsCompanion < 0) {
                        this.IsEnabledMessage.ColorUtils(position, true);
                    } else {
                        this.IsEnabledMessage.ColorUtils(position, false);
                    }
                    this.IsEnabledMessageCompanion = false;
                }
            }
        }
        this.WakelockPlusApiCompanion = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.ToggleMessage.getScrollState() == 0 && (!this.ColorUtils.IsEnabledMessage)) {
            this.ToggleMessage.scrollBy(i, 0);
        }
        this.ColorUtilsCompanion = i;
        setInitialPrefetchItemCount(2);
        return super.scrollHorizontallyBy(i, recycler, state);
    }
}
