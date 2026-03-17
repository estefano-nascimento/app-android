package com.evrencoskun.tableview.sort;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ColumnSortComparator extends AbstractSortComparator implements Comparator<List<ISortableModel>> {
    private int ColorUtils;

    @Override // java.util.Comparator
    public /* synthetic */ int compare(List<ISortableModel> list, List<ISortableModel> list2) {
        Object objIsEnabledMessage = list.get(this.ColorUtils).IsEnabledMessage();
        Object objIsEnabledMessage2 = list2.get(this.ColorUtils).IsEnabledMessage();
        if (this.IsEnabledMessage == SortState.DESCENDING) {
            return FlutterError(objIsEnabledMessage2, objIsEnabledMessage);
        }
        return FlutterError(objIsEnabledMessage, objIsEnabledMessage2);
    }
}
