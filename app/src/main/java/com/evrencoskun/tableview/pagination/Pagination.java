package com.evrencoskun.tableview.pagination;

import com.evrencoskun.tableview.adapter.AdapterDataSetChangedListener;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.RowHeaderRecyclerViewAdapter;
import com.evrencoskun.tableview.filter.FilterChangedListener;
import com.evrencoskun.tableview.sort.ColumnSortStateChangedListener;
import com.evrencoskun.tableview.sort.ISortableModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Pagination implements IPagination {
    private OnTableViewPageTurnedListener ColorUtils;
    private int ColorUtilsCompanion;
    private CellRecyclerViewAdapter<List<ISortableModel>> FlutterError;
    private RowHeaderRecyclerViewAdapter<ISortableModel> IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private List<ISortableModel> Messages_gKt;
    private int ToggleMessage;
    private List<List<ISortableModel>> WakelockPlusApi;

    /* JADX INFO: renamed from: com.evrencoskun.tableview.pagination.Pagination$2, reason: invalid class name */
    class AnonymousClass2 extends FilterChangedListener<ISortableModel> {
    }

    /* JADX INFO: renamed from: com.evrencoskun.tableview.pagination.Pagination$3, reason: invalid class name */
    class AnonymousClass3 extends ColumnSortStateChangedListener {
    }

    public interface OnTableViewPageTurnedListener {
    }

    private void FlutterError() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            arrayList.addAll(this.WakelockPlusApi);
            arrayList2.addAll(this.Messages_gKt);
            this.ToggleMessage = 1;
            arrayList.size();
        } else {
            int i2 = this.IsEnabledMessageCompanion * i;
            int size = i2 > this.WakelockPlusApi.size() ? this.WakelockPlusApi.size() : this.IsEnabledMessageCompanion * this.ColorUtilsCompanion;
            for (int i3 = i2 - i; i3 < size; i3++) {
                arrayList.add(this.WakelockPlusApi.get(i3));
                arrayList2.add(this.Messages_gKt.get(i3));
            }
            this.ToggleMessage = (int) Math.ceil(((double) this.WakelockPlusApi.size()) / ((double) this.ColorUtilsCompanion));
        }
        this.IsEnabledMessage.ColorUtilsCompanion(arrayList2);
        this.FlutterError.ColorUtilsCompanion(arrayList);
        if (this.ColorUtils != null) {
            arrayList.size();
        }
    }

    /* JADX INFO: renamed from: com.evrencoskun.tableview.pagination.Pagination$1, reason: invalid class name */
    class AnonymousClass1 extends AdapterDataSetChangedListener {
        final /* synthetic */ Pagination ColorUtils;

        @Override // com.evrencoskun.tableview.adapter.AdapterDataSetChangedListener
        public final void ColorUtils(List list) {
            this.ColorUtils.Messages_gKt = new ArrayList(list);
            Pagination.FlutterError(this.ColorUtils);
        }

        @Override // com.evrencoskun.tableview.adapter.AdapterDataSetChangedListener
        public final void FlutterError(List list) {
            this.ColorUtils.WakelockPlusApi = new ArrayList(list);
            Pagination.FlutterError(this.ColorUtils);
        }
    }

    static /* synthetic */ void FlutterError(Pagination pagination) {
        pagination.FlutterError();
        int i = pagination.IsEnabledMessageCompanion;
        int i2 = pagination.ToggleMessage;
        if ((i > i2 || i <= 0) && i > i2 && i2 > 0) {
            i = i2;
        }
        pagination.IsEnabledMessageCompanion = i;
        pagination.FlutterError();
    }
}
