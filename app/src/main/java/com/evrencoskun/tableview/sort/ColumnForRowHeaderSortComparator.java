package com.evrencoskun.tableview.sort;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ColumnForRowHeaderSortComparator implements Comparator<ISortableModel> {
    private int ColorUtils;
    private ColumnSortComparator ColorUtilsCompanion;
    private SortState FlutterError;
    private List<ISortableModel> IsEnabledMessage;
    private List<List<ISortableModel>> IsEnabledMessageCompanion;

    @Override // java.util.Comparator
    public /* synthetic */ int compare(ISortableModel iSortableModel, ISortableModel iSortableModel2) {
        Object objIsEnabledMessage = this.IsEnabledMessageCompanion.get(this.IsEnabledMessage.indexOf(iSortableModel)).get(this.ColorUtils).IsEnabledMessage();
        Object objIsEnabledMessage2 = this.IsEnabledMessageCompanion.get(this.IsEnabledMessage.indexOf(iSortableModel2)).get(this.ColorUtils).IsEnabledMessage();
        if (this.FlutterError == SortState.DESCENDING) {
            return ColumnSortComparator.FlutterError(objIsEnabledMessage2, objIsEnabledMessage);
        }
        return ColumnSortComparator.FlutterError(objIsEnabledMessage, objIsEnabledMessage2);
    }
}
