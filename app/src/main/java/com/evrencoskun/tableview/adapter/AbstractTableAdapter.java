package com.evrencoskun.tableview.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.ColumnHeaderRecyclerViewAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.RowHeaderRecyclerViewAdapter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractTableAdapter<CH, RH, C> implements ITableAdapter<CH, RH, C> {
    public ITableView ArtificialStackFrames;
    protected List<List<C>> ColorUtils;
    protected List<CH> ColorUtilsCompanion;
    public List<AdapterDataSetChangedListener<CH, RH, C>> FlutterError;
    public int IsEnabledMessage;
    public CellRecyclerViewAdapter IsEnabledMessageCompanion;
    public View Messages_gKt;
    public ColumnHeaderRecyclerViewAdapter<CH> ToggleMessage;
    public int ToggleMessageCompanion;
    protected List<RH> WakelockPlusApi;
    public RowHeaderRecyclerViewAdapter<RH> WakelockPlusApiCompanion;

    public final void FlutterError() {
        Context context = this.ArtificialStackFrames.getContext();
        this.ToggleMessage = new ColumnHeaderRecyclerViewAdapter<>(context, this.ColorUtilsCompanion, this);
        this.WakelockPlusApiCompanion = new RowHeaderRecyclerViewAdapter<>(context, this.WakelockPlusApi, this);
        this.IsEnabledMessageCompanion = new CellRecyclerViewAdapter(context, this.ColorUtils, this.ArtificialStackFrames);
    }

    public final void FlutterError(List<CH> list, List<RH> list2, List<List<C>> list3) {
        Object obj;
        if (list != null) {
            this.ColorUtilsCompanion = list;
            this.ArtificialStackFrames.IsEnabledMessage().IsEnabledMessage.clear();
            this.ToggleMessage.ColorUtils(this.ColorUtilsCompanion);
            List<AdapterDataSetChangedListener<CH, RH, C>> list4 = this.FlutterError;
            if (list4 != null) {
                for (AdapterDataSetChangedListener<CH, RH, C> adapterDataSetChangedListener : list4) {
                }
            }
        }
        if (list2 != null) {
            this.WakelockPlusApi = list2;
            this.WakelockPlusApiCompanion.ColorUtils(list2);
            List<RH> list5 = this.WakelockPlusApi;
            List<AdapterDataSetChangedListener<CH, RH, C>> list6 = this.FlutterError;
            if (list6 != null) {
                Iterator<AdapterDataSetChangedListener<CH, RH, C>> it = list6.iterator();
                while (it.hasNext()) {
                    it.next().ColorUtils(list5);
                }
            }
        }
        if (list3 != null) {
            this.ColorUtils = list3;
            this.ArtificialStackFrames.FlutterError().IsEnabledMessage.clear();
            this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils);
            List<List<C>> list7 = this.ColorUtils;
            List<AdapterDataSetChangedListener<CH, RH, C>> list8 = this.FlutterError;
            if (list8 != null) {
                Iterator<AdapterDataSetChangedListener<CH, RH, C>> it2 = list8.iterator();
                while (it2.hasNext()) {
                    it2.next().FlutterError(list7);
                }
            }
        }
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty() || list3 == null || list3.isEmpty() || (obj = this.ArtificialStackFrames) == null || this.Messages_gKt != null) {
            if (this.Messages_gKt != null) {
                if (list2 != null && !list2.isEmpty()) {
                    this.Messages_gKt.setVisibility(0);
                } else {
                    this.Messages_gKt.setVisibility(8);
                }
            }
        } else {
            View viewFlutterError = FlutterError((ViewGroup) obj);
            this.Messages_gKt = viewFlutterError;
            this.ArtificialStackFrames.addView(viewFlutterError, new FrameLayout.LayoutParams(this.ToggleMessageCompanion, this.IsEnabledMessage));
        }
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final ITableView IsEnabledMessageCompanion() {
        return this.ArtificialStackFrames;
    }
}
