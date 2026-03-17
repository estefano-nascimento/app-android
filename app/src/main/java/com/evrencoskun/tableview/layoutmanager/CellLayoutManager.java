package com.evrencoskun.tableview.layoutmanager;

import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.listener.scroll.HorizontalRecyclerViewListener;
import com.evrencoskun.tableview.util.TableViewUtils;

/* JADX INFO: loaded from: classes4.dex */
public class CellLayoutManager extends LinearLayoutManager {
    ITableView ColorUtils;
    private HorizontalRecyclerViewListener ColorUtilsCompanion;
    public CellRecyclerView FlutterError;
    public final SparseArray<SparseIntArray> IsEnabledMessage;
    private ColumnHeaderLayoutManager IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private boolean WakelockPlusApi;
    private int WakelockPlusApiCompanion;

    public CellLayoutManager(Context context, ITableView iTableView) {
        super(context);
        this.IsEnabledMessage = new SparseArray<>();
        this.WakelockPlusApiCompanion = 0;
        this.ColorUtils = iTableView;
        this.IsEnabledMessageCompanion = iTableView.IsEnabledMessage();
        this.FlutterError = iTableView.WakelockPlusApiCompanion();
        setOrientation(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = this.ColorUtils.ToggleMessage();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.FlutterError.getScrollState() == 0 && !(!this.FlutterError.IsEnabledMessage)) {
            this.FlutterError.scrollBy(0, i);
        }
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        this.WakelockPlusApiCompanion = i;
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0) {
            this.WakelockPlusApiCompanion = 0;
        }
    }

    public final void ColorUtils(int i, boolean z) {
        IsEnabledMessageCompanion(i, -99999, false);
        if (this.WakelockPlusApi && z) {
            new Handler().post(new Runnable() { // from class: com.evrencoskun.tableview.layoutmanager.CellLayoutManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.FlutterError.FlutterError(true);
                }
            });
        }
    }

    private int IsEnabledMessageCompanion(int i, int i2, boolean z) {
        int iIsEnabledMessageCompanion;
        int i3 = this.IsEnabledMessageCompanion.IsEnabledMessage.get(i, -1);
        View viewFindViewByPosition = this.IsEnabledMessageCompanion.findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            return -1;
        }
        int left = viewFindViewByPosition.getLeft() + i3 + 1;
        if (z) {
            iIsEnabledMessageCompanion = left;
            for (int iFindLastVisibleItemPosition = findLastVisibleItemPosition(); iFindLastVisibleItemPosition >= findFirstVisibleItemPosition(); iFindLastVisibleItemPosition--) {
                iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, iFindLastVisibleItemPosition, i2, iIsEnabledMessageCompanion, i3);
            }
        } else {
            iIsEnabledMessageCompanion = left;
            for (int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition++) {
                iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, iFindFirstVisibleItemPosition, i2, iIsEnabledMessageCompanion, i3);
            }
        }
        return iIsEnabledMessageCompanion;
    }

    private int IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5) {
        CellRecyclerView cellRecyclerView = (CellRecyclerView) findViewByPosition(i2);
        if (cellRecyclerView != null) {
            ColumnLayoutManager columnLayoutManager = (ColumnLayoutManager) cellRecyclerView.getLayoutManager();
            SparseIntArray sparseIntArray = this.IsEnabledMessage.get(i2);
            int i6 = sparseIntArray != null ? sparseIntArray.get(i, -1) : -1;
            View viewFindViewByPosition = columnLayoutManager.findViewByPosition(i);
            if (viewFindViewByPosition != null && (i6 != i5 || this.WakelockPlusApi)) {
                if (i6 != i5) {
                    TableViewUtils.ColorUtils(viewFindViewByPosition, i5);
                    IsEnabledMessage(i2, i, i5);
                } else {
                    i5 = i6;
                }
                if (i3 != -99999 && viewFindViewByPosition.getLeft() != i3) {
                    int iMax = Math.max(viewFindViewByPosition.getLeft(), i3);
                    int iMin = Math.min(viewFindViewByPosition.getLeft(), i3);
                    viewFindViewByPosition.setLeft(i3);
                    if (this.ColorUtilsCompanion.ColorUtils > 0 && i == columnLayoutManager.findFirstVisibleItemPosition() && this.ColorUtils.ColorUtils().getScrollState() != 0) {
                        int i7 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
                        int i8 = this.ColorUtilsCompanion.ColorUtils + (iMax - iMin);
                        this.ColorUtilsCompanion.ColorUtils = i8;
                        columnLayoutManager.scrollToPositionWithOffset(i7, i8);
                    }
                }
                if (viewFindViewByPosition.getWidth() != i5) {
                    if (i3 != -99999) {
                        int left = viewFindViewByPosition.getLeft() + i5 + 1;
                        viewFindViewByPosition.setRight(left);
                        columnLayoutManager.layoutDecoratedWithMargins(viewFindViewByPosition, viewFindViewByPosition.getLeft(), viewFindViewByPosition.getTop(), viewFindViewByPosition.getRight(), viewFindViewByPosition.getBottom());
                        i4 = left;
                    }
                    this.WakelockPlusApi = true;
                }
            }
        }
        return i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i, int i2) {
        super.measureChildWithMargins(view, i, i2);
        if (this.ColorUtils._BOUNDARY()) {
            return;
        }
        int position = getPosition(view);
        ColumnLayoutManager columnLayoutManager = (ColumnLayoutManager) ((CellRecyclerView) view).getLayoutManager();
        if (this.ColorUtils.ColorUtils().getScrollState() != 0) {
            if (columnLayoutManager.IsEnabledMessageCompanion) {
                if (this.WakelockPlusApiCompanion < 0) {
                    ColorUtilsCompanion(true);
                } else {
                    ColorUtilsCompanion(false);
                }
                columnLayoutManager.IsEnabledMessageCompanion = false;
            }
            columnLayoutManager.setInitialPrefetchItemCount(columnLayoutManager.getChildCount());
            return;
        }
        if (columnLayoutManager.ColorUtilsCompanion == 0 && this.ColorUtils.ColorUtils().getScrollState() == 0) {
            if (columnLayoutManager.IsEnabledMessageCompanion) {
                this.Messages_gKt = true;
                columnLayoutManager.IsEnabledMessageCompanion = false;
            }
            if (this.Messages_gKt && this.ColorUtils.ToggleMessageCompanion().findLastVisibleItemPosition() == position) {
                FlutterError(false);
                this.Messages_gKt = false;
            }
        }
    }

    public final void IsEnabledMessage(int i, int i2, int i3) {
        SparseIntArray sparseIntArray = this.IsEnabledMessage.get(i);
        if (sparseIntArray == null) {
            sparseIntArray = new SparseIntArray();
        }
        sparseIntArray.put(i2, i3);
        this.IsEnabledMessage.put(i, sparseIntArray);
    }

    private void ColorUtilsCompanion(boolean z) {
        ColumnHeaderLayoutManager columnHeaderLayoutManager = this.IsEnabledMessageCompanion;
        int left = columnHeaderLayoutManager.findViewByPosition(columnHeaderLayoutManager.findFirstVisibleItemPosition()).getLeft();
        for (int iFindFirstVisibleItemPosition = this.IsEnabledMessageCompanion.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < this.IsEnabledMessageCompanion.findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition++) {
            left = IsEnabledMessageCompanion(iFindFirstVisibleItemPosition, left, z);
        }
        this.WakelockPlusApi = false;
    }

    public final void FlutterError(boolean z) {
        ColumnHeaderLayoutManager columnHeaderLayoutManager = this.IsEnabledMessageCompanion;
        int left = columnHeaderLayoutManager.findViewByPosition(columnHeaderLayoutManager.findFirstVisibleItemPosition()).getLeft();
        for (int iFindFirstVisibleItemPosition = columnHeaderLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < columnHeaderLayoutManager.findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition++) {
            int i = columnHeaderLayoutManager.IsEnabledMessage.get(iFindFirstVisibleItemPosition, -1) + left;
            View viewFindViewByPosition = columnHeaderLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            viewFindViewByPosition.setLeft(left);
            viewFindViewByPosition.setRight(i);
            columnHeaderLayoutManager.layoutDecoratedWithMargins(viewFindViewByPosition, viewFindViewByPosition.getLeft(), viewFindViewByPosition.getTop(), viewFindViewByPosition.getRight(), viewFindViewByPosition.getBottom());
            left = i + 1;
        }
        int i2 = this.ColorUtils.ColorUtilsCompanion().ColorUtilsCompanion;
        ColumnHeaderLayoutManager columnHeaderLayoutManager2 = this.IsEnabledMessageCompanion;
        int left2 = columnHeaderLayoutManager2.findViewByPosition(columnHeaderLayoutManager2.findFirstVisibleItemPosition()).getLeft();
        int iFindFirstVisibleItemPosition2 = this.IsEnabledMessageCompanion.findFirstVisibleItemPosition();
        for (int iFindFirstVisibleItemPosition3 = this.IsEnabledMessageCompanion.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition3 < this.IsEnabledMessageCompanion.findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition3++) {
            int i3 = this.IsEnabledMessageCompanion.IsEnabledMessage.get(iFindFirstVisibleItemPosition3, -1);
            View viewFindViewByPosition2 = this.IsEnabledMessageCompanion.findViewByPosition(iFindFirstVisibleItemPosition3);
            if (viewFindViewByPosition2 != null) {
                for (int iFindFirstVisibleItemPosition4 = findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition4 < findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition4++) {
                    CellRecyclerView cellRecyclerView = (CellRecyclerView) findViewByPosition(iFindFirstVisibleItemPosition4);
                    if (cellRecyclerView != null) {
                        ColumnLayoutManager columnLayoutManager = (ColumnLayoutManager) cellRecyclerView.getLayoutManager();
                        if (!z && i2 != cellRecyclerView.ColorUtilsCompanion) {
                            columnLayoutManager.scrollToPositionWithOffset(iFindFirstVisibleItemPosition2, left2);
                        }
                        if (columnLayoutManager != null) {
                            SparseIntArray sparseIntArray = this.IsEnabledMessage.get(iFindFirstVisibleItemPosition4);
                            int i4 = sparseIntArray != null ? sparseIntArray.get(iFindFirstVisibleItemPosition3, -1) : -1;
                            View viewFindViewByPosition3 = columnLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition3);
                            if (viewFindViewByPosition3 != null && (i4 != i3 || this.WakelockPlusApi)) {
                                if (i4 != i3) {
                                    TableViewUtils.ColorUtils(viewFindViewByPosition3, i3);
                                    IsEnabledMessage(iFindFirstVisibleItemPosition4, iFindFirstVisibleItemPosition3, i3);
                                }
                                if (viewFindViewByPosition2.getLeft() != viewFindViewByPosition3.getLeft() || viewFindViewByPosition2.getRight() != viewFindViewByPosition3.getRight()) {
                                    viewFindViewByPosition3.setLeft(viewFindViewByPosition2.getLeft());
                                    viewFindViewByPosition3.setRight(viewFindViewByPosition2.getRight() + 1);
                                    columnLayoutManager.layoutDecoratedWithMargins(viewFindViewByPosition3, viewFindViewByPosition3.getLeft(), viewFindViewByPosition3.getTop(), viewFindViewByPosition3.getRight(), viewFindViewByPosition3.getBottom());
                                    this.WakelockPlusApi = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.WakelockPlusApi = false;
    }
}
